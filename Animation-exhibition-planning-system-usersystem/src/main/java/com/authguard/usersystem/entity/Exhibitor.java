package com.authguard.usersystem.entity;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

@Data
public class Exhibitor {
    @JsonProperty("exhibitorId")
    private Long exhibitorId;

    @JsonProperty("uId")
    private String uId;

    @JsonProperty("companyName")
    private String companyName;

    @JsonProperty("contactPerson")
    private String contactPerson;

    @JsonProperty("contactPhone")
    private String contactPhone;

    @JsonProperty("description")
    private String description;

    @JsonProperty("image")
    private String image;

    @JsonProperty("status")
    private Long status;

    @JsonProperty("createBy")
    private String createBy;

    @JsonProperty("createTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Date createTime;

    @JsonProperty("updateBy")
    private String updateBy;

    @JsonProperty("updateTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Date updateTime;

    @JsonProperty("remark")
    private String remark;
}