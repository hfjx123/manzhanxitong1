package com.managementor.Anime.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 租赁记录对象 a_costume_rentals
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class ACostumeRentals extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long rentalId;

    /** 服饰ID */
    @Excel(name = "服饰ID")
    private String costumeId;

    /** 客户姓名 */
    @Excel(name = "客户姓名")
    private String uName;

    /** 联系方式 */
    @Excel(name = "联系方式")
    private String uPhone;

    /** 租借时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "租借时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date rentalTime;

    /** 归还时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "归还时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date returnTime;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    /** 用户编号 */
    private Long userId;

    /** 部门编号 */
    private Long deptId;

    public void setRentalId(Long rentalId) 
    {
        this.rentalId = rentalId;
    }

    public Long getRentalId() 
    {
        return rentalId;
    }
    public void setCostumeId(String costumeId) 
    {
        this.costumeId = costumeId;
    }

    public String getCostumeId() 
    {
        return costumeId;
    }
    public void setuName(String uName) 
    {
        this.uName = uName;
    }

    public String getuName() 
    {
        return uName;
    }
    public void setuPhone(String uPhone) 
    {
        this.uPhone = uPhone;
    }

    public String getuPhone() 
    {
        return uPhone;
    }
    public void setRentalTime(Date rentalTime) 
    {
        this.rentalTime = rentalTime;
    }

    public Date getRentalTime() 
    {
        return rentalTime;
    }
    public void setReturnTime(Date returnTime) 
    {
        this.returnTime = returnTime;
    }

    public Date getReturnTime() 
    {
        return returnTime;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    public void setDeptId(Long deptId) 
    {
        this.deptId = deptId;
    }

    public Long getDeptId() 
    {
        return deptId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("rentalId", getRentalId())
            .append("costumeId", getCostumeId())
            .append("uName", getuName())
            .append("uPhone", getuPhone())
            .append("rentalTime", getRentalTime())
            .append("returnTime", getReturnTime())
            .append("status", getStatus())
            .append("userId", getUserId())
            .append("deptId", getDeptId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
