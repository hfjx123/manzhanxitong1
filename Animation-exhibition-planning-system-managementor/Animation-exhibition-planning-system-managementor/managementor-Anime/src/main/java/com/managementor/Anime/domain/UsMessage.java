package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 用户信息对象 us_message
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class UsMessage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 信息ID */
    private Long messageId;

    /** 账号ID */
    @Excel(name = "账号ID")
    private Long accountId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String messageName;

    /** 年龄 */
    @Excel(name = "年龄")
    private Long messageAge;

    /** 性别 */
    @Excel(name = "性别")
    private String messageSex;

    /** 地址 */
    @Excel(name = "地址")
    private String messageAddress;

    public void setMessageId(Long messageId) 
    {
        this.messageId = messageId;
    }

    public Long getMessageId() 
    {
        return messageId;
    }
    public void setAccountId(Long accountId) 
    {
        this.accountId = accountId;
    }

    public Long getAccountId() 
    {
        return accountId;
    }
    public void setMessageName(String messageName) 
    {
        this.messageName = messageName;
    }

    public String getMessageName() 
    {
        return messageName;
    }
    public void setMessageAge(Long messageAge) 
    {
        this.messageAge = messageAge;
    }

    public Long getMessageAge() 
    {
        return messageAge;
    }
    public void setMessageSex(String messageSex) 
    {
        this.messageSex = messageSex;
    }

    public String getMessageSex() 
    {
        return messageSex;
    }
    public void setMessageAddress(String messageAddress) 
    {
        this.messageAddress = messageAddress;
    }

    public String getMessageAddress() 
    {
        return messageAddress;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("messageId", getMessageId())
            .append("accountId", getAccountId())
            .append("messageName", getMessageName())
            .append("messageAge", getMessageAge())
            .append("messageSex", getMessageSex())
            .append("messageAddress", getMessageAddress())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
