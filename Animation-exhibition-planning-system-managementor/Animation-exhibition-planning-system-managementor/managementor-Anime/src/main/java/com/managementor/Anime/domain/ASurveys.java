package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 问卷管理对象 a_surveys
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class ASurveys extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long surveyId;

    /** 问卷标题 */
    @Excel(name = "问卷标题")
    private String title;

    /** 问卷内容 */
    @Excel(name = "问卷内容")
    private String content;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setSurveyId(Long surveyId) 
    {
        this.surveyId = surveyId;
    }

    public Long getSurveyId() 
    {
        return surveyId;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("surveyId", getSurveyId())
            .append("title", getTitle())
            .append("content", getContent())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
