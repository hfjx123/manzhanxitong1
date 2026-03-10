package com.managementor.Anime.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 动漫服饰对象 a_costumes
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class ACostumes extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long costumeId;

    /** 名字 */
    @Excel(name = "名字")
    private String name;

    /** 分类 */
    @Excel(name = "分类")
    private String category;

    /** 描述 */
    @Excel(name = "描述")
    private String description;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 租赁费用 */
    @Excel(name = "租赁费用")
    private BigDecimal rentalFee;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setCostumeId(Long costumeId) 
    {
        this.costumeId = costumeId;
    }

    public Long getCostumeId() 
    {
        return costumeId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setCategory(String category) 
    {
        this.category = category;
    }

    public String getCategory() 
    {
        return category;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setImage(String image) 
    {
        this.image = image;
    }

    public String getImage() 
    {
        return image;
    }
    public void setRentalFee(BigDecimal rentalFee) 
    {
        this.rentalFee = rentalFee;
    }

    public BigDecimal getRentalFee() 
    {
        return rentalFee;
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
            .append("costumeId", getCostumeId())
            .append("name", getName())
            .append("category", getCategory())
            .append("description", getDescription())
            .append("image", getImage())
            .append("rentalFee", getRentalFee())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
