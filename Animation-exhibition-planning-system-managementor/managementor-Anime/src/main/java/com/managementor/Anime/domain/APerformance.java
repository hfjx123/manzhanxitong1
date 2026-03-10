package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 表演管理对象 a_performance
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class APerformance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long performanceId;

    /** 表演名称 */
    @Excel(name = "表演名称")
    private String name;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 表演描述 */
    @Excel(name = "表演描述")
    private String description;

    /** 表演地点 */
    @Excel(name = "表演地点")
    private String location;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setPerformanceId(Long performanceId) 
    {
        this.performanceId = performanceId;
    }

    public Long getPerformanceId() 
    {
        return performanceId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setImage(String image) 
    {
        this.image = image;
    }

    public String getImage() 
    {
        return image;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getLocation() 
    {
        return location;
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
            .append("performanceId", getPerformanceId())
            .append("name", getName())
            .append("image", getImage())
            .append("description", getDescription())
            .append("location", getLocation())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
