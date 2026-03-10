package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 展位管理对象 a_booths
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class ABooths extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long boothId;

    /** 展位编号 */
    @Excel(name = "展位编号")
    private String boothNumber;

    /** 展位位置 */
    @Excel(name = "展位位置")
    private String location;

    /** 展位大小 */
    @Excel(name = "展位大小")
    private String size;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setBoothId(Long boothId) 
    {
        this.boothId = boothId;
    }

    public Long getBoothId() 
    {
        return boothId;
    }
    public void setBoothNumber(String boothNumber) 
    {
        this.boothNumber = boothNumber;
    }

    public String getBoothNumber() 
    {
        return boothNumber;
    }
    public void setLocation(String location) 
    {
        this.location = location;
    }

    public String getLocation() 
    {
        return location;
    }
    public void setSize(String size) 
    {
        this.size = size;
    }

    public String getSize() 
    {
        return size;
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
            .append("boothId", getBoothId())
            .append("boothNumber", getBoothNumber())
            .append("location", getLocation())
            .append("size", getSize())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
