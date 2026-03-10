package com.authguard.usersystem.entity;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

@Data
public class CompetitionApplication {
    @JsonProperty("applicationId")
    private Long applicationId;

    @JsonProperty("competitionId")
    private Long competitionId;

    @JsonProperty("uId")
    private Long uId;

    @JsonProperty("applyTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Date applyTime;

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

    @Override
    public String toString() {
        return "CompetitionApplication{" +
                "applicationId=" + applicationId +
                ", competitionId=" + competitionId +
                ", uId=" + uId +
                ", applyTime=" + applyTime +
                ", status=" + status +
                ", createBy='" + createBy + '\'' +
                ", createTime=" + createTime +
                ", updateBy='" + updateBy + '\'' +
                ", updateTime=" + updateTime +
                ", remark='" + remark + '\'' +
                '}';
    }
}