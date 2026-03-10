package com.managementor.common.core.async;

import java.util.function.Consumer;
import java.util.function.Function;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import com.managementor.common.core.domain.AsyncTask;
import com.managementor.common.core.service.AsyncTaskService;

/**
 * 异步任务执行器
 * 提供异步任务执行和进度跟踪功能
 *
 * @author managementor
 * @date 2025-01-05
 */
@Component
public class AsyncTaskExecutor
{
    private static final Logger log = LoggerFactory.getLogger(AsyncTaskExecutor.class);

    @Autowired
    private AsyncTaskService asyncTaskService;

    /**
     * 执行异步任务（带进度回调）
     *
     * @param taskId 任务ID
     * @param taskName 任务名称
     * @param taskFunction 任务执行函数，参数为进度更新回调
     */
    @Async("threadPoolTaskExecutor")
    public void executeWithProgress(String taskId, String taskName, Consumer<ProgressCallback> taskFunction)
    {
        AsyncTask task = asyncTaskService.createTask(taskId, taskName);

        try
        {
            ProgressCallback callback = new ProgressCallback()
            {
                @Override
                public void update(Integer progress, String message)
                {
                    asyncTaskService.updateProgress(taskId, progress, message);
                    log.debug("任务进度更新: taskId={}, progress={}%, message={}", taskId, progress, message);
                }
            };

            // 执行任务
            taskFunction.accept(callback);

            // 任务完成
            asyncTaskService.completeTask(taskId, null);
            log.info("异步任务执行完成: taskId={}, taskName={}", taskId, taskName);
        }
        catch (Exception e)
        {
            asyncTaskService.failTask(taskId, e.getMessage());
            log.error("异步任务执行失败: taskId={}, taskName={}", taskId, taskName, e);
        }
    }

    /**
     * 执行异步任务（带进度回调和结果返回）
     *
     * @param taskId 任务ID
     * @param taskName 任务名称
     * @param taskFunction 任务执行函数，参数为进度更新回调，返回结果数据
     */
    @Async("threadPoolTaskExecutor")
    public void executeWithProgressAndResult(String taskId, String taskName, Function<ProgressCallback, String> taskFunction)
    {
        AsyncTask task = asyncTaskService.createTask(taskId, taskName);

        try
        {
            ProgressCallback callback = new ProgressCallback()
            {
                @Override
                public void update(Integer progress, String message)
                {
                    asyncTaskService.updateProgress(taskId, progress, message);
                    log.debug("任务进度更新: taskId={}, progress={}%, message={}", taskId, progress, message);
                }
            };

            // 执行任务并获取结果
            String resultData = taskFunction.apply(callback);

            // 任务完成
            asyncTaskService.completeTask(taskId, resultData);
            log.info("异步任务执行完成: taskId={}, taskName={}", taskId, taskName);
        }
        catch (Exception e)
        {
            asyncTaskService.failTask(taskId, e.getMessage());
            log.error("异步任务执行失败: taskId={}, taskName={}", taskId, taskName, e);
        }
    }

    /**
     * 执行异步任务（无进度跟踪）
     *
     * @param taskId 任务ID
     * @param taskName 任务名称
     * @param task 任务执行函数
     */
    @Async("threadPoolTaskExecutor")
    public void execute(String taskId, String taskName, Runnable task)
    {
        AsyncTask asyncTask = asyncTaskService.createTask(taskId, taskName);

        try
        {
            task.run();
            asyncTaskService.completeTask(taskId, null);
            log.info("异步任务执行完成: taskId={}, taskName={}", taskId, taskName);
        }
        catch (Exception e)
        {
            asyncTaskService.failTask(taskId, e.getMessage());
            log.error("异步任务执行失败: taskId={}, taskName={}", taskId, taskName, e);
        }
    }

    /**
     * 执行异步任务（带用户ID）
     *
     * @param taskId 任务ID
     * @param taskName 任务名称
     * @param userId 用户ID
     * @param taskFunction 任务执行函数
     */
    @Async("threadPoolTaskExecutor")
    public void executeWithUser(String taskId, String taskName, Long userId, Consumer<ProgressCallback> taskFunction)
    {
        AsyncTask task = asyncTaskService.createTask(taskId, taskName);
        task.setUserId(userId);

        try
        {
            ProgressCallback callback = new ProgressCallback()
            {
                @Override
                public void update(Integer progress, String message)
                {
                    asyncTaskService.updateProgress(taskId, progress, message);
                    log.debug("任务进度更新: taskId={}, progress={}%, message={}", taskId, progress, message);
                }
            };

            // 执行任务
            taskFunction.accept(callback);

            // 任务完成
            asyncTaskService.completeTask(taskId, null);
            log.info("异步任务执行完成: taskId={}, taskName={}, userId={}", taskId, taskName, userId);
        }
        catch (Exception e)
        {
            asyncTaskService.failTask(taskId, e.getMessage());
            log.error("异步任务执行失败: taskId={}, taskName={}, userId={}", taskId, taskName, userId, e);
        }
    }

    /**
     * 生成唯一任务ID
     *
     * @param prefix 前缀
     * @return 任务ID
     */
    public static String generateTaskId(String prefix)
    {
        return prefix + "_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 10000);
    }

    /**
     * 进度回调接口
     */
    public interface ProgressCallback
    {
        /**
         * 更新进度
         *
         * @param progress 进度（0-100）
         * @param message 消息
         */
        void update(Integer progress, String message);
    }
}


