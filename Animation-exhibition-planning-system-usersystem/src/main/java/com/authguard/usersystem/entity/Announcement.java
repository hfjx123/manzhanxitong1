package com.authguard.usersystem.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Announcement {
    private Long announcementId;
    private String title;
    private String content;
    private String image;
    private Long status;
    private String createBy;
    private Date createTime;
    private String updateBy;
    private Date updateTime;
    private String remark;
}