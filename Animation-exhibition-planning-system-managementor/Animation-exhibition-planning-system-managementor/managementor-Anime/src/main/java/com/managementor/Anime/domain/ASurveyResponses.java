package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 问卷答复对象 a_survey_responses
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class ASurveyResponses extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long responseId;

    /** 问卷ID */
    @Excel(name = "问卷ID")
    private String surveyId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private String uId;

    /** 答复内容 */
    @Excel(name = "答复内容")
    private String content;

    public void setResponseId(Long responseId) 
    {
        this.responseId = responseId;
    }

    public Long getResponseId() 
    {
        return responseId;
    }
    public void setSurveyId(String surveyId) 
    {
        this.surveyId = surveyId;
    }

    public String getSurveyId() 
    {
        return surveyId;
    }
    public void setuId(String uId) 
    {
        this.uId = uId;
    }

    public String getuId() 
    {
        return uId;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("responseId", getResponseId())
            .append("surveyId", getSurveyId())
            .append("uId", getuId())
            .append("content", getContent())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
