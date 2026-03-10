package com.managementor.Anime.service;

import java.util.List;
import com.managementor.Anime.domain.AFeedback;

/**
 * 投诉建议Service接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface IAFeedbackService 
{
    /**
     * 查询投诉建议
     * 
     * @param id 投诉建议主键
     * @return 投诉建议
     */
    public AFeedback selectAFeedbackById(Long id);

    /**
     * 查询投诉建议列表
     * 
     * @param aFeedback 投诉建议
     * @return 投诉建议集合
     */
    public List<AFeedback> selectAFeedbackList(AFeedback aFeedback);

    /**
     * 新增投诉建议
     * 
     * @param aFeedback 投诉建议
     * @return 结果
     */
    public int insertAFeedback(AFeedback aFeedback);

    /**
     * 修改投诉建议
     * 
     * @param aFeedback 投诉建议
     * @return 结果
     */
    public int updateAFeedback(AFeedback aFeedback);

    /**
     * 批量删除投诉建议
     * 
     * @param ids 需要删除的投诉建议主键集合
     * @return 结果
     */
    public int deleteAFeedbackByIds(Long[] ids);

    /**
     * 删除投诉建议信息
     * 
     * @param id 投诉建议主键
     * @return 结果
     */
    public int deleteAFeedbackById(Long id);
}
