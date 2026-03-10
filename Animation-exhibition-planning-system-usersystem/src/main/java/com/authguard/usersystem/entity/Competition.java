package com.authguard.usersystem.entity;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

@Data
public class Competition {
    @JsonProperty("competitionId")
    private Long competitionId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("rules")
    private String rules;

  @JsonProperty("image")
  private String image;

    @JsonProperty("location")
    private String location;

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

    @Override
    public String toString() {
        return "Competition{" +
                "competitionId=" + competitionId +
                ", name='" + name + '\'' +
                ", rules='" + rules + '\'' +
                ", image='" + image + '\'' +
                ", location='" + location + '\'' +
                ", createBy='" + createBy + '\'' +
                ", createTime=" + createTime +
                ", updateBy='" + updateBy + '\'' +
                ", updateTime=" + updateTime +
                ", remark='" + remark + '\'' +
                '}';
    }
}