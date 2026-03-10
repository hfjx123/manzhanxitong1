package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ABoothApplicationsMapper;
import com.managementor.Anime.domain.ABoothApplications;
import com.managementor.Anime.service.IABoothApplicationsService;

/**
 * 展位申请Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ABoothApplicationsServiceImpl implements IABoothApplicationsService 
{
    @Autowired
    private ABoothApplicationsMapper aBoothApplicationsMapper;

    /**
     * 查询展位申请
     * 
     * @param applicationId 展位申请主键
     * @return 展位申请
     */
    @Override
    public ABoothApplications selectABoothApplicationsByApplicationId(Long applicationId)
    {
        return aBoothApplicationsMapper.selectABoothApplicationsByApplicationId(applicationId);
    }

    /**
     * 查询展位申请列表
     * 
     * @param aBoothApplications 展位申请
     * @return 展位申请
     */
    @Override
    public List<ABoothApplications> selectABoothApplicationsList(ABoothApplications aBoothApplications)
    {
        return aBoothApplicationsMapper.selectABoothApplicationsList(aBoothApplications);
    }

    /**
     * 新增展位申请
     * 
     * @param aBoothApplications 展位申请
     * @return 结果
     */
    @Override
    public int insertABoothApplications(ABoothApplications aBoothApplications)
    {
        aBoothApplications.setCreateTime(DateUtils.getNowDate());
        return aBoothApplicationsMapper.insertABoothApplications(aBoothApplications);
    }

    /**
     * 修改展位申请
     * 
     * @param aBoothApplications 展位申请
     * @return 结果
     */
    @Override
    public int updateABoothApplications(ABoothApplications aBoothApplications)
    {
        aBoothApplications.setUpdateTime(DateUtils.getNowDate());
        return aBoothApplicationsMapper.updateABoothApplications(aBoothApplications);
    }

    /**
     * 批量删除展位申请
     * 
     * @param applicationIds 需要删除的展位申请主键
     * @return 结果
     */
    @Override
    public int deleteABoothApplicationsByApplicationIds(Long[] applicationIds)
    {
        return aBoothApplicationsMapper.deleteABoothApplicationsByApplicationIds(applicationIds);
    }

    /**
     * 删除展位申请信息
     * 
     * @param applicationId 展位申请主键
     * @return 结果
     */
    @Override
    public int deleteABoothApplicationsByApplicationId(Long applicationId)
    {
        return aBoothApplicationsMapper.deleteABoothApplicationsByApplicationId(applicationId);
    }
}
