package com.managementor.web.controller.system;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.managementor.common.core.controller.BaseController;
import com.managementor.common.core.domain.AjaxResult;
import com.managementor.common.core.domain.AsyncTask;
import com.managementor.common.core.service.AsyncTaskService;
import com.managementor.common.utils.SecurityUtils;

/**
 * 异步任务管理Controller
 * 提供任务状态查询、进度跟踪等REST接口
 *
 * @author managementor
 * @date 2025-01-05
 */
@RestController
@RequestMapping("/system/asyncTask")
public class AsyncTaskController extends BaseController
{
    @Autowired
    private AsyncTaskService asyncTaskService;

    /**
     * 获取任务详情
     *
     * @param taskId 任务ID
     * @return 任务详情
     */
    @GetMapping("/{taskId}")
    public AjaxResult getTask(@PathVariable String taskId)
    {
        AsyncTask task = asyncTaskService.getTask(taskId);
        if (task == null)
        {
            return error("任务不存在");
        }
        return success(task);
    }

    /**
     * 获取任务进度
     *
     * @param taskId 任务ID
     * @return 任务进度信息
     */
    @GetMapping("/progress/{taskId}")
    public AjaxResult getProgress(@PathVariable String taskId)
    {
        AsyncTask task = asyncTaskService.getTask(taskId);
        if (task == null)
        {
            return error("任务不存在");
        }
        AjaxResult result = AjaxResult.success();
        result.put("taskId", task.getTaskId());
        result.put("taskName", task.getTaskName());
        result.put("status", task.getStatus());
        result.put("progress", task.getProgress());
        result.put("message", task.getMessage());
        return result;
    }

    /**
     * 获取当前用户的任务列表
     *
     * @return 任务列表
     */
    @GetMapping("/myTasks")
    public AjaxResult getMyTasks()
    {
        Long userId = SecurityUtils.getUserId();
        List<AsyncTask> tasks = asyncTaskService.getTasksByUserId(userId);
        return success(tasks);
    }

    /**
     * 获取所有任务列表（管理员接口）
     *
     * @return 所有任务列表
     */
    @GetMapping("/list")
    public AjaxResult getAllTasks()
    {
        List<AsyncTask> tasks = asyncTaskService.getAllTasks();
        return success(tasks);
    }

    /**
     * 按状态获取任务列表
     *
     * @param status 任务状态（RUNNING/SUCCESS/FAILED/CANCELLED）
     * @return 任务列表
     */
    @GetMapping("/listByStatus/{status}")
    public AjaxResult getTasksByStatus(@PathVariable String status)
    {
        List<AsyncTask> tasks = asyncTaskService.getTasksByStatus(status);
        return success(tasks);
    }

    /**
     * 取消任务
     *
     * @param taskId 任务ID
     * @return 操作结果
     */
    @PostMapping("/cancel/{taskId}")
    public AjaxResult cancelTask(@PathVariable String taskId)
    {
        AsyncTask task = asyncTaskService.getTask(taskId);
        if (task == null)
        {
            return error("任务不存在");
        }
        if (!"RUNNING".equals(task.getStatus()))
        {
            return error("只能取消运行中的任务");
        }
        asyncTaskService.cancelTask(taskId);
        return success("任务已取消");
    }

    /**
     * 删除已完成的任务记录
     *
     * @param taskId 任务ID
     * @return 操作结果
     */
    @DeleteMapping("/{taskId}")
    public AjaxResult removeTask(@PathVariable String taskId)
    {
        AsyncTask task = asyncTaskService.getTask(taskId);
        if (task == null)
        {
            return error("任务不存在");
        }
        if ("RUNNING".equals(task.getStatus()))
        {
            return error("不能删除运行中的任务");
        }
        asyncTaskService.removeTask(taskId);
        return success("任务已删除");
    }

    /**
     * 手动触发清理过期任务
     *
     * @return 操作结果
     */
    @PostMapping("/clean")
    public AjaxResult cleanTasks()
    {
        asyncTaskService.cleanCompletedTasks();
        return success("清理完成");
    }

    /**
     * 获取任务统计信息
     *
     * @return 统计信息
     */
    @GetMapping("/statistics")
    public AjaxResult getStatistics()
    {
        AjaxResult result = AjaxResult.success();
        result.put("total", asyncTaskService.getTaskCount());
        result.put("running", asyncTaskService.getTasksByStatus("RUNNING").size());
        result.put("success", asyncTaskService.getTasksByStatus("SUCCESS").size());
        result.put("failed", asyncTaskService.getTasksByStatus("FAILED").size());
        result.put("cancelled", asyncTaskService.getTasksByStatus("CANCELLED").size());
        return result;
    }
}
