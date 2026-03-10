package com.managementor.quartz.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.managementor.common.core.service.AsyncTaskService;

/**
 * 异步任务清理定时任务
 * 自动清理已完成的过期异步任务
 *
 * @author managementor
 * @date 2025-01-05
 */
@Component("asyncTaskCleanTask")
public class AsyncTaskCleanTask
{
    private static final Logger log = LoggerFactory.getLogger(AsyncTaskCleanTask.class);

    @Autowired
    private AsyncTaskService asyncTaskService;

    /**
     * 清理已完成的过期任务
     * 建议cron: 0 0 * * * ? (每小时执行一次)
     */
    public void cleanExpiredTasks()
    {
        log.info("开始清理过期异步任务...");
        int beforeCount = asyncTaskService.getTaskCount();
        asyncTaskService.cleanCompletedTasks();
        int afterCount = asyncTaskService.getTaskCount();
        int cleanedCount = beforeCount - afterCount;
        log.info("清理过期异步任务完成，共清理{}个任务，剩余{}个任务", cleanedCount, afterCount);
    }

    /**
     * 输出任务统计信息
     * 建议cron: 0 0/30 * * * ? (每30分钟执行一次)
     */
    public void printTaskStatistics()
    {
        int total = asyncTaskService.getTaskCount();
        int running = asyncTaskService.getTasksByStatus("RUNNING").size();
        int success = asyncTaskService.getTasksByStatus("SUCCESS").size();
        int failed = asyncTaskService.getTasksByStatus("FAILED").size();
        int cancelled = asyncTaskService.getTasksByStatus("CANCELLED").size();

        log.info("异步任务统计 - 总数:{}, 运行中:{}, 成功:{}, 失败:{}, 已取消:{}",
                total, running, success, failed, cancelled);
    }
}
