package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.AFeedback;

/**
 * 投诉建议Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface AFeedbackMapper 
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
     * 删除投诉建议
     * 
     * @param id 投诉建议主键
     * @return 结果
     */
    public int deleteAFeedbackById(Long id);

    /**
     * 批量删除投诉建议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAFeedbackByIds(Long[] ids);
}
