package com.managementor.Anime.mapper;

import java.util.List;
import com.managementor.Anime.domain.ASurveys;

/**
 * 问卷管理Mapper接口
 * 
 * @author managementor
 * @date 2025-04-22
 */
public interface ASurveysMapper 
{
    /**
     * 查询问卷管理
     * 
     * @param surveyId 问卷管理主键
     * @return 问卷管理
     */
    public ASurveys selectASurveysBySurveyId(Long surveyId);

    /**
     * 查询问卷管理列表
     * 
     * @param aSurveys 问卷管理
     * @return 问卷管理集合
     */
    public List<ASurveys> selectASurveysList(ASurveys aSurveys);

    /**
     * 新增问卷管理
     * 
     * @param aSurveys 问卷管理
     * @return 结果
     */
    public int insertASurveys(ASurveys aSurveys);

    /**
     * 修改问卷管理
     * 
     * @param aSurveys 问卷管理
     * @return 结果
     */
    public int updateASurveys(ASurveys aSurveys);

    /**
     * 删除问卷管理
     * 
     * @param surveyId 问卷管理主键
     * @return 结果
     */
    public int deleteASurveysBySurveyId(Long surveyId);

    /**
     * 批量删除问卷管理
     * 
     * @param surveyIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteASurveysBySurveyIds(Long[] surveyIds);
}
