package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.ASurveyResponses;

/**
 * 问卷答复Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface ASurveyResponsesMapper 
{
    /**
     * 查询问卷答复
     * 
     * @param responseId 问卷答复主键
     * @return 问卷答复
     */
    public ASurveyResponses selectASurveyResponsesByResponseId(Long responseId);

    /**
     * 查询问卷答复列表
     * 
     * @param aSurveyResponses 问卷答复
     * @return 问卷答复集合
     */
    public List<ASurveyResponses> selectASurveyResponsesList(ASurveyResponses aSurveyResponses);

    /**
     * 新增问卷答复
     * 
     * @param aSurveyResponses 问卷答复
     * @return 结果
     */
    public int insertASurveyResponses(ASurveyResponses aSurveyResponses);

    /**
     * 修改问卷答复
     * 
     * @param aSurveyResponses 问卷答复
     * @return 结果
     */
    public int updateASurveyResponses(ASurveyResponses aSurveyResponses);

    /**
     * 删除问卷答复
     * 
     * @param responseId 问卷答复主键
     * @return 结果
     */
    public int deleteASurveyResponsesByResponseId(Long responseId);

    /**
     * 批量删除问卷答复
     * 
     * @param responseIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteASurveyResponsesByResponseIds(Long[] responseIds);
}
