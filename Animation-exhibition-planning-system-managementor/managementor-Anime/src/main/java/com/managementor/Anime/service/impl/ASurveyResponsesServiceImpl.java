package com.managementor.Anime.service.impl;

import java.util.List;
import com.managementor.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.managementor.Anime.mapper.ASurveyResponsesMapper;
import com.managementor.Anime.domain.ASurveyResponses;
import com.managementor.Anime.service.IASurveyResponsesService;

/**
 * 问卷答复Service业务层处理
 * 
 * @author managementor
 * @date 2025-04-22
 */
@Service
public class ASurveyResponsesServiceImpl implements IASurveyResponsesService 
{
    @Autowired
    private ASurveyResponsesMapper aSurveyResponsesMapper;

    /**
     * 查询问卷答复
     * 
     * @param responseId 问卷答复主键
     * @return 问卷答复
     */
    @Override
    public ASurveyResponses selectASurveyResponsesByResponseId(Long responseId)
    {
        return aSurveyResponsesMapper.selectASurveyResponsesByResponseId(responseId);
    }

    /**
     * 查询问卷答复列表
     * 
     * @param aSurveyResponses 问卷答复
     * @return 问卷答复
     */
    @Override
    public List<ASurveyResponses> selectASurveyResponsesList(ASurveyResponses aSurveyResponses)
    {
        return aSurveyResponsesMapper.selectASurveyResponsesList(aSurveyResponses);
    }

    /**
     * 新增问卷答复
     * 
     * @param aSurveyResponses 问卷答复
     * @return 结果
     */
    @Override
    public int insertASurveyResponses(ASurveyResponses aSurveyResponses)
    {
        aSurveyResponses.setCreateTime(DateUtils.getNowDate());
        return aSurveyResponsesMapper.insertASurveyResponses(aSurveyResponses);
    }

    /**
     * 修改问卷答复
     * 
     * @param aSurveyResponses 问卷答复
     * @return 结果
     */
    @Override
    public int updateASurveyResponses(ASurveyResponses aSurveyResponses)
    {
        aSurveyResponses.setUpdateTime(DateUtils.getNowDate());
        return aSurveyResponsesMapper.updateASurveyResponses(aSurveyResponses);
    }

    /**
     * 批量删除问卷答复
     * 
     * @param responseIds 需要删除的问卷答复主键
     * @return 结果
     */
    @Override
    public int deleteASurveyResponsesByResponseIds(Long[] responseIds)
    {
        return aSurveyResponsesMapper.deleteASurveyResponsesByResponseIds(responseIds);
    }

    /**
     * 删除问卷答复信息
     * 
     * @param responseId 问卷答复主键
     * @return 结果
     */
    @Override
    public int deleteASurveyResponsesByResponseId(Long responseId)
    {
        return aSurveyResponsesMapper.deleteASurveyResponsesByResponseId(responseId);
    }
}
