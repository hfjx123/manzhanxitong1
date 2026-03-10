package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 抽奖活动对象 a_lotteries
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class ALotteries extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long lotteryId;

    /** 抽奖名称 */
    @Excel(name = "抽奖名称")
    private String name;

    /** 抽奖介绍 */
    @Excel(name = "抽奖介绍")
    private String description;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 抽奖地点 */
    @Excel(name = "抽奖地点")
    private String location;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setLotteryId(Long lotteryId) 
    {
        this.lotteryId = lotteryId;
    }

    public Long getLotteryId() 
    {
        return lotteryId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("lotteryId", getLotteryId())
            .append("name", getName())
            .append("description", getDescription())
            .append("image", getImage())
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
