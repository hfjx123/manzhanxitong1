package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 比赛管理对象 a_competitions
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class ACompetitions extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long competitionId;

    /** 比赛名称 */
    @Excel(name = "比赛名称")
    private String name;

    /** 比赛规则 */
    @Excel(name = "比赛规则")
    private String rules;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 比赛地点 */
    @Excel(name = "比赛地点")
    private String location;

    public void setCompetitionId(Long competitionId) 
    {
        this.competitionId = competitionId;
    }

    public Long getCompetitionId() 
    {
        return competitionId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setRules(String rules) 
    {
        this.rules = rules;
    }

    public String getRules() 
    {
        return rules;
    }
    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getLocation() 
    {
        return location;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("competitionId", getCompetitionId())
            .append("name", getName())
            .append("rules", getRules())
            .append("image", getImage())
            .append("location", getLocation())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
