package com.managementor.Anime.service.impl;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import com.alibaba.excel.EasyExcel;
import com.managementor.Anime.domain.excel.ATicketOrdersExcel;
import com.managementor.common.config.RuoYiConfig;
import com.managementor.common.core.service.AsyncTaskService;
import com.managementor.common.utils.DateUtils;
import com.managementor.common.utils.redis.RedisLockUtil;
import com.managementor.common.exception.ServiceException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ATicketOrdersMapper;
import com.managementor.Anime.domain.ATicketOrders;
import com.managementor.Anime.service.IATicketOrdersService;

/**
 * 门票订单Service业务层处理
 *
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ATicketOrdersServiceImpl implements IATicketOrdersService
{
    private static final Logger log = LoggerFactory.getLogger(ATicketOrdersServiceImpl.class);

    /** 门票订单锁前缀 */
    private static final String TICKET_ORDER_LOCK_PREFIX = "ticket:order:";

    @Autowired
    private ATicketOrdersMapper aTicketOrdersMapper;

    @Autowired
    private RedisLockUtil redisLockUtil;

    @Autowired
    private AsyncTaskService asyncTaskService;

    /**
     * 查询门票订单
     * 
     * @param orderId 门票订单主键
     * @return 门票订单
     */
    @Override
    public ATicketOrders selectATicketOrdersByOrderId(Long orderId)
    {
        return aTicketOrdersMapper.selectATicketOrdersByOrderId(orderId);
    }

    /**
     * 查询门票订单列表
     * 
     * @param aTicketOrders 门票订单
     * @return 门票订单
     */
    @Override
    public List<ATicketOrders> selectATicketOrdersList(ATicketOrders aTicketOrders)
    {
        return aTicketOrdersMapper.selectATicketOrdersList(aTicketOrders);
    }

    /**
     * 新增门票订单（使用Redis分布式锁防止超卖）
     *
     * @param aTicketOrders 门票订单
     * @return 结果
     */
    @Override
    public int insertATicketOrders(ATicketOrders aTicketOrders)
    {
        Long ticketId = aTicketOrders.getTicketId();
        if (ticketId == null)
        {
            throw new ServiceException("门票ID不能为空");
        }

        String lockKey = TICKET_ORDER_LOCK_PREFIX + ticketId;
        log.info("尝试获取门票订单锁, ticketId: {}", ticketId);

        // 使用分布式锁执行下单操作，防止并发超卖
        return redisLockUtil.executeWithLock(lockKey, 10, TimeUnit.SECONDS, () -> {
            log.info("成功获取门票订单锁, ticketId: {}, 开始处理订单", ticketId);
            aTicketOrders.setCreateTime(DateUtils.getNowDate());
            int result = aTicketOrdersMapper.insertATicketOrders(aTicketOrders);
            log.info("门票订单创建完成, ticketId: {}, orderId: {}", ticketId, aTicketOrders.getOrderId());
            return result;
        });
    }

    /**
     * 修改门票订单
     * 
     * @param aTicketOrders 门票订单
     * @return 结果
     */
    @Override
    public int updateATicketOrders(ATicketOrders aTicketOrders)
    {
        aTicketOrders.setUpdateTime(DateUtils.getNowDate());
        return aTicketOrdersMapper.updateATicketOrders(aTicketOrders);
    }

    /**
     * 批量删除门票订单
     * 
     * @param orderIds 需要删除的门票订单主键
     * @return 结果
     */
    @Override
    public int deleteATicketOrdersByOrderIds(Long[] orderIds)
    {
        return aTicketOrdersMapper.deleteATicketOrdersByOrderIds(orderIds);
    }

    /**
     * 删除门票订单信息
     *
     * @param orderId 门票订单主键
     * @return 结果
     */
    @Override
    public int deleteATicketOrdersByOrderId(Long orderId)
    {
        return aTicketOrdersMapper.deleteATicketOrdersByOrderId(orderId);
    }

    /**
     * 异步导出门票订单（大数据量）
     * 使用EasyExcel分批处理，并通过AsyncTaskService跟踪进度
     *
     * @param aTicketOrders 查询条件
     * @param taskId 任务ID
     */
    @Async
    @Override
    public void asyncExportOrders(ATicketOrders aTicketOrders, String taskId)
    {
        log.info("开始异步导出门票订单, taskId: {}", taskId);
        try
        {
            // 更新任务状态为进行中
            asyncTaskService.updateProgress(taskId, 10, "正在查询数据...");

            // 查询数据
            List<ATicketOrders> list = aTicketOrdersMapper.selectATicketOrdersList(aTicketOrders);
            int total = list.size();
            log.info("异步导出: 共查询到 {} 条数据, taskId: {}", total, taskId);

            asyncTaskService.updateProgress(taskId, 30, "数据查询完成，正在转换数据...");

            // 转换为Excel对象
            List<ATicketOrdersExcel> excelList = new ArrayList<>();
            for (int i = 0; i < list.size(); i++)
            {
                ATicketOrders item = list.get(i);
                ATicketOrdersExcel excel = new ATicketOrdersExcel();
                BeanUtils.copyProperties(item, excel);
                excelList.add(excel);

                // 每处理1000条更新一次进度
                if ((i + 1) % 1000 == 0)
                {
                    int progress = 30 + (int) ((i + 1) * 50.0 / total);
                    asyncTaskService.updateProgress(taskId, progress, "已处理 " + (i + 1) + "/" + total + " 条数据");
                }
            }

            asyncTaskService.updateProgress(taskId, 80, "正在生成Excel文件...");

            // 生成文件路径
            String downloadPath = RuoYiConfig.getDownloadPath();
            File dir = new File(downloadPath);
            if (!dir.exists())
            {
                dir.mkdirs();
            }
            String fileName = "门票订单_" + System.currentTimeMillis() + ".xlsx";
            String filePath = downloadPath + fileName;

            // 使用EasyExcel写入文件
            EasyExcel.write(filePath, ATicketOrdersExcel.class)
                    .sheet("订单列表")
                    .doWrite(excelList);

            log.info("异步导出完成, taskId: {}, filePath: {}", taskId, filePath);

            // 完成任务，返回文件路径
            asyncTaskService.completeTask(taskId, "/profile/download/" + fileName);
        }
        catch (Exception e)
        {
            log.error("异步导出门票订单失败, taskId: {}", taskId, e);
            asyncTaskService.failTask(taskId, "导出失败: " + e.getMessage());
        }
    }
}
