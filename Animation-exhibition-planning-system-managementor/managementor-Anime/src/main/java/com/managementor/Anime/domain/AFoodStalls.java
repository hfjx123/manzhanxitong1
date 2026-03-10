package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 餐饮管理对象 a_food_stalls
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class AFoodStalls extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long stallId;

    /** 摊位名称 */
    @Excel(name = "摊位名称")
    private String name;

    /** 位置 */
    @Excel(name = "位置")
    private String location;

    /** 菜单信息 */
    @Excel(name = "菜单信息")
    private String menu;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setStallId(Long stallId) 
    {
        this.stallId = stallId;
    }

    public Long getStallId() 
    {
        return stallId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getLocation() 
    {
        return location;
    }
    public void setMenu(String menu) 
    {
        this.menu = menu;
    }

    public String getMenu() 
    {
        return menu;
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
            .append("stallId", getStallId())
            .append("name", getName())
            .append("location", getLocation())
            .append("menu", getMenu())
            .append("image", getImage())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
