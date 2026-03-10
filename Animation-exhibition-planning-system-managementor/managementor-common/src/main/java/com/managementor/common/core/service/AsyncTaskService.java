package com.managementor.common.core.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;
import com.managementor.common.core.domain.AsyncTask;

/**
 * 异步任务服务类
 * 管理异步任务的创建、更新和查询（使用内存存储，生产环境可改为Redis）
 * 
 * @author managementor
 * @date 2025-01-XX
 */
@Service
public class AsyncTaskService
{
    /** 任务存储（key: taskId, value: AsyncTask） */
    private static final Map<String, AsyncTask> taskStore = new ConcurrentHashMap<>();

    /**
     * 创建任务
     * 
     * @param taskId 任务ID
     * @param taskName 任务名称
     * @return 任务对象
     */
    public AsyncTask createTask(String taskId, String taskName)
    {
        AsyncTask task = new AsyncTask(taskId, taskName);
        taskStore.put(taskId, task);
        return task;
    }

    /**
     * 更新任务进度
     * 
     * @param taskId 任务ID
     * @param progress 进度（0-100）
     * @param message 消息
     */
    public void updateProgress(String taskId, Integer progress, String message)
    {
        AsyncTask task = taskStore.get(taskId);
        if (task != null)
        {
            task.setProgress(progress);
            if (message != null)
            {
                task.setMessage(message);
            }
        }
    }

    /**
     * 完成任务
     * 
     * @param taskId 任务ID
     * @param resultData 结果数据
     */
    public void completeTask(String taskId, String resultData)
    {
        AsyncTask task = taskStore.get(taskId);
        if (task != null)
        {
            task.setStatus("SUCCESS");
            task.setProgress(100);
            task.setEndTime(new java.util.Date());
            if (resultData != null)
            {
                task.setResultData(resultData);
            }
        }
    }

    /**
     * 任务失败
     * 
     * @param taskId 任务ID
     * @param message 错误消息
     */
    public void failTask(String taskId, String message)
    {
        AsyncTask task = taskStore.get(taskId);
        if (task != null)
        {
            task.setStatus("FAILED");
            task.setEndTime(new java.util.Date());
            task.setMessage(message);
        }
    }

    /**
     * 取消任务
     * 
     * @param taskId 任务ID
     */
    public void cancelTask(String taskId)
    {
        AsyncTask task = taskStore.get(taskId);
        if (task != null)
        {
            task.setStatus("CANCELLED");
            task.setEndTime(new java.util.Date());
        }
    }

    /**
     * 获取任务
     * 
     * @param taskId 任务ID
     * @return 任务对象
     */
    public AsyncTask getTask(String taskId)
    {
        return taskStore.get(taskId);
    }

    /**
     * 删除任务
     * 
     * @param taskId 任务ID
     */
    public void removeTask(String taskId)
    {
        taskStore.remove(taskId);
    }

    /**
     * 清理已完成的任务（保留最近1小时的任务）
     */
    public void cleanCompletedTasks()
    {
        long oneHourAgo = System.currentTimeMillis() - 3600000;
        taskStore.entrySet().removeIf(entry -> {
            AsyncTask task = entry.getValue();
            if (task.getEndTime() != null && task.getEndTime().getTime() < oneHourAgo)
            {
                return true;
            }
            return false;
        });
    }

    /**
     * 获取所有任务列表
     *
     * @return 所有任务列表
     */
    public java.util.List<AsyncTask> getAllTasks()
    {
        return new java.util.ArrayList<>(taskStore.values());
    }

    /**
     * 根据用户ID获取任务列表
     *
     * @param userId 用户ID
     * @return 用户的任务列表
     */
    public java.util.List<AsyncTask> getTasksByUserId(Long userId)
    {
        return taskStore.values().stream()
                .filter(task -> userId != null && userId.equals(task.getUserId()))
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * 根据状态获取任务列表
     *
     * @param status 任务状态
     * @return 指定状态的任务列表
     */
    public java.util.List<AsyncTask> getTasksByStatus(String status)
    {
        return taskStore.values().stream()
                .filter(task -> status != null && status.equals(task.getStatus()))
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * 获取任务总数
     *
     * @return 任务总数
     */
    public int getTaskCount()
    {
        return taskStore.size();
    }

    /**
     * 判断任务是否存在
     *
     * @param taskId 任务ID
     * @return 是否存在
     */
    public boolean existsTask(String taskId)
    {
        return taskStore.containsKey(taskId);
    }
}


