package com.managementor.common.core.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * 异步任务实体类
 * 用于跟踪异步任务的执行状态和进度
 * 
 * @author managementor
 * @date 2025-01-XX
 */
public class AsyncTask implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 任务ID */
    private String taskId;

    /** 任务名称 */
    private String taskName;

    /** 任务状态：RUNNING-执行中, SUCCESS-成功, FAILED-失败, CANCELLED-已取消 */
    private String status;

    /** 任务进度（0-100） */
    private Integer progress;

    /** 开始时间 */
    private Date startTime;

    /** 结束时间 */
    private Date endTime;

    /** 任务结果消息 */
    private String message;

    /** 任务结果数据（JSON格式） */
    private String resultData;

    /** 创建用户ID */
    private Long userId;

    public AsyncTask()
    {
        this.status = "RUNNING";
        this.progress = 0;
        this.startTime = new Date();
    }

    public AsyncTask(String taskId, String taskName)
    {
        this();
        this.taskId = taskId;
        this.taskName = taskName;
    }

    public String getTaskId()
    {
        return taskId;
    }

    public void setTaskId(String taskId)
    {
        this.taskId = taskId;
    }

    public String getTaskName()
    {
        return taskName;
    }

    public void setTaskName(String taskName)
    {
        this.taskName = taskName;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public Integer getProgress()
    {
        return progress;
    }

    public void setProgress(Integer progress)
    {
        this.progress = progress;
    }

    public Date getStartTime()
    {
        return startTime;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Date getEndTime()
    {
        return endTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    public String getMessage()
    {
        return message;
    }

    public void setMessage(String message)
    {
        this.message = message;
    }

    public String getResultData()
    {
        return resultData;
    }

    public void setResultData(String resultData)
    {
        this.resultData = resultData;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }
}


