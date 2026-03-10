package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ACostumeRentalsMapper;
import com.managementor.Anime.domain.ACostumeRentals;
import com.managementor.Anime.service.IACostumeRentalsService;

/**
 * 租赁记录Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ACostumeRentalsServiceImpl implements IACostumeRentalsService 
{
    @Autowired
    private ACostumeRentalsMapper aCostumeRentalsMapper;

    /**
     * 查询租赁记录
     * 
     * @param rentalId 租赁记录主键
     * @return 租赁记录
     */
    @Override
    public ACostumeRentals selectACostumeRentalsByRentalId(Long rentalId)
    {
        return aCostumeRentalsMapper.selectACostumeRentalsByRentalId(rentalId);
    }

    /**
     * 查询租赁记录列表
     * 
     * @param aCostumeRentals 租赁记录
     * @return 租赁记录
     */
    @Override
    public List<ACostumeRentals> selectACostumeRentalsList(ACostumeRentals aCostumeRentals)
    {
        return aCostumeRentalsMapper.selectACostumeRentalsList(aCostumeRentals);
    }

    /**
     * 新增租赁记录
     * 
     * @param aCostumeRentals 租赁记录
     * @return 结果
     */
    @Override
    public int insertACostumeRentals(ACostumeRentals aCostumeRentals)
    {
        aCostumeRentals.setCreateTime(DateUtils.getNowDate());
        return aCostumeRentalsMapper.insertACostumeRentals(aCostumeRentals);
    }

    /**
     * 修改租赁记录
     * 
     * @param aCostumeRentals 租赁记录
     * @return 结果
     */
    @Override
    public int updateACostumeRentals(ACostumeRentals aCostumeRentals)
    {
        aCostumeRentals.setUpdateTime(DateUtils.getNowDate());
        return aCostumeRentalsMapper.updateACostumeRentals(aCostumeRentals);
    }

    /**
     * 批量删除租赁记录
     * 
     * @param rentalIds 需要删除的租赁记录主键
     * @return 结果
     */
    @Override
    public int deleteACostumeRentalsByRentalIds(Long[] rentalIds)
    {
        return aCostumeRentalsMapper.deleteACostumeRentalsByRentalIds(rentalIds);
    }

    /**
     * 删除租赁记录信息
     * 
     * @param rentalId 租赁记录主键
     * @return 结果
     */
    @Override
    public int deleteACostumeRentalsByRentalId(Long rentalId)
    {
        return aCostumeRentalsMapper.deleteACostumeRentalsByRentalId(rentalId);
    }
}
