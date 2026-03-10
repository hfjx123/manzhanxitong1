package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.AFeedbackMapper;
import com.managementor.Anime.domain.AFeedback;
import com.managementor.Anime.service.IAFeedbackService;

/**
 * 投诉建议Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class AFeedbackServiceImpl implements IAFeedbackService 
{
    @Autowired
    private AFeedbackMapper aFeedbackMapper;

    /**
     * 查询投诉建议
     * 
     * @param id 投诉建议主键
     * @return 投诉建议
     */
    @Override
    public AFeedback selectAFeedbackById(Long id)
    {
        return aFeedbackMapper.selectAFeedbackById(id);
    }

    /**
     * 查询投诉建议列表
     * 
     * @param aFeedback 投诉建议
     * @return 投诉建议
     */
    @Override
    public List<AFeedback> selectAFeedbackList(AFeedback aFeedback)
    {
        return aFeedbackMapper.selectAFeedbackList(aFeedback);
    }

    /**
     * 新增投诉建议
     * 
     * @param aFeedback 投诉建议
     * @return 结果
     */
    @Override
    public int insertAFeedback(AFeedback aFeedback)
    {
        aFeedback.setCreateTime(DateUtils.getNowDate());
        return aFeedbackMapper.insertAFeedback(aFeedback);
    }

    /**
     * 修改投诉建议
     * 
     * @param aFeedback 投诉建议
     * @return 结果
     */
    @Override
    public int updateAFeedback(AFeedback aFeedback)
    {
        aFeedback.setUpdateTime(DateUtils.getNowDate());
        return aFeedbackMapper.updateAFeedback(aFeedback);
    }

    /**
     * 批量删除投诉建议
     * 
     * @param ids 需要删除的投诉建议主键
     * @return 结果
     */
    @Override
    public int deleteAFeedbackByIds(Long[] ids)
    {
        return aFeedbackMapper.deleteAFeedbackByIds(ids);
    }

    /**
     * 删除投诉建议信息
     * 
     * @param id 投诉建议主键
     * @return 结果
     */
    @Override
    public int deleteAFeedbackById(Long id)
    {
        return aFeedbackMapper.deleteAFeedbackById(id);
    }
}
