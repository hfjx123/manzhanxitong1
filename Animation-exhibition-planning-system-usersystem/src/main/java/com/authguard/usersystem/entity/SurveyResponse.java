package com.authguard.usersystem.entity;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;

@Data
public class SurveyResponse {
    @JsonProperty("responseId")
    private Long responseId;

    @JsonProperty("surveyId")
    private String surveyId;

    @JsonProperty("uId")
    private String uId;

    @JsonProperty("content")
    private String content;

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
        return "SurveyResponse{" +
                "responseId=" + responseId +
                ", surveyId='" + surveyId + '\'' +
                ", uId='" + uId + '\'' +
                ", content='" + content + '\'' +
                ", createBy='" + createBy + '\'' +
                ", createTime=" + createTime +
                ", updateBy='" + updateBy + '\'' +
                ", updateTime=" + updateTime +
                ", remark='" + remark + '\'' +
                '}';
    }
}