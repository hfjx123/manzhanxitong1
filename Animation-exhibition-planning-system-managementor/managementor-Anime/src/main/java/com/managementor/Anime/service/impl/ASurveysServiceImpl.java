package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ASurveysMapper;
import com.managementor.Anime.domain.ASurveys;
import com.managementor.Anime.service.IASurveysService;

/**
 * 问卷管理Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ASurveysServiceImpl implements IASurveysService 
{
    @Autowired
    private ASurveysMapper aSurveysMapper;

    /**
     * 查询问卷管理
     * 
     * @param surveyId 问卷管理主键
     * @return 问卷管理
     */
    @Override
    public ASurveys selectASurveysBySurveyId(Long surveyId)
    {
        return aSurveysMapper.selectASurveysBySurveyId(surveyId);
    }

    /**
     * 查询问卷管理列表
     * 
     * @param aSurveys 问卷管理
     * @return 问卷管理
     */
    @Override
    public List<ASurveys> selectASurveysList(ASurveys aSurveys)
    {
        return aSurveysMapper.selectASurveysList(aSurveys);
    }

    /**
     * 新增问卷管理
     * 
     * @param aSurveys 问卷管理
     * @return 结果
     */
    @Override
    public int insertASurveys(ASurveys aSurveys)
    {
        aSurveys.setCreateTime(DateUtils.getNowDate());
        return aSurveysMapper.insertASurveys(aSurveys);
    }

    /**
     * 修改问卷管理
     * 
     * @param aSurveys 问卷管理
     * @return 结果
     */
    @Override
    public int updateASurveys(ASurveys aSurveys)
    {
        aSurveys.setUpdateTime(DateUtils.getNowDate());
        return aSurveysMapper.updateASurveys(aSurveys);
    }

    /**
     * 批量删除问卷管理
     * 
     * @param surveyIds 需要删除的问卷管理主键
     * @return 结果
     */
    @Override
    public int deleteASurveysBySurveyIds(Long[] surveyIds)
    {
        return aSurveysMapper.deleteASurveysBySurveyIds(surveyIds);
    }

    /**
     * 删除问卷管理信息
     * 
     * @param surveyId 问卷管理主键
     * @return 结果
     */
    @Override
    public int deleteASurveysBySurveyId(Long surveyId)
    {
        return aSurveysMapper.deleteASurveysBySurveyId(surveyId);
    }
}
