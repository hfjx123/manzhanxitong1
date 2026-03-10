package com.managementor.Anime.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.managementor.common.annotation.Excel;
import com.managementor.common.core.domain.BaseEntity;

/**
 * 宣传信息对象 a_announcements
 * 
 * @author managementor
 * @date 2025-04-22
 */
public class AAnnouncements extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long announcementId;

    /** 宣传标题 */
    @Excel(name = "宣传标题")
    private String title;

    /** 宣传内容 */
    @Excel(name = "宣传内容")
    private String content;

    /** 图片 */
    @Excel(name = "图片")
    private String image;

    /** 状态 */
    @Excel(name = "状态")
    private Long status;

    public void setAnnouncementId(Long announcementId) 
    {
        this.announcementId = announcementId;
    }

    public Long getAnnouncementId() 
    {
        return announcementId;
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
    public void setImage(String image) 
    {
        this.image = image;
    }

    public String getImage() 
    {
        return image;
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
            .append("announcementId", getAnnouncementId())
            .append("title", getTitle())
            .append("content", getContent())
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
