package com.managementor.Anime.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 展位申请对象 a_booth_applications
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class ABoothApplications extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long applicationId;

    /** 参展商ID */
    @Excel(name = "参展商ID")
    private Long exhibitorId;

    /** 展位ID */
    @Excel(name = "展位ID")
    private String boothId;

    /** 申请时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyTime;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setApplicationId(Long applicationId) 
    {
        this.applicationId = applicationId;
    }

    public Long getApplicationId() 
    {
        return applicationId;
    }
    public void setExhibitorId(Long exhibitorId) 
    {
        this.exhibitorId = exhibitorId;
    }

    public Long getExhibitorId() 
    {
        return exhibitorId;
    }
    public void setBoothId(String boothId) 
    {
        this.boothId = boothId;
    }

    public String getBoothId() 
    {
        return boothId;
    }
    public void setApplyTime(Date applyTime) 
    {
        this.applyTime = applyTime;
    }

    public Date getApplyTime() 
    {
        return applyTime;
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
            .append("applicationId", getApplicationId())
            .append("exhibitorId", getExhibitorId())
            .append("boothId", getBoothId())
            .append("applyTime", getApplyTime())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
