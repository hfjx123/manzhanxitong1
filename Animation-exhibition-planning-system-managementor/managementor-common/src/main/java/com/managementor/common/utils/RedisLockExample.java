package com.managementor.common.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * Redis分布式锁使用示例
 *
 * @author managementor
 */
@Component
public class RedisLockExample {

    @Autowired
    private RedisLock redisLock;

    /**
     * 示例1: 非阻塞方式获取锁
     */
    public void example1_TryLock() {
        String lockKey = "order:create:user123";
        String lockValue = redisLock.tryLock(lockKey);

        if (lockValue != null) {
            try {
                // 执行业务逻辑
                System.out.println("创建订单...");
            } finally {
                // 释放锁
                redisLock.unlock(lockKey, lockValue);
            }
        } else {
            System.out.println("系统繁忙，请稍后重试");
        }
    }

    /**
     * 示例2: 阻塞方式获取锁
     */
    public void example2_Lock() throws InterruptedException {
        String lockKey = "inventory:deduct:product456";
        // 阻塞等待最多5秒
        String lockValue = redisLock.lock(lockKey, 30, 5, TimeUnit.SECONDS);

        if (lockValue != null) {
            try {
                // 执行库存扣减
                System.out.println("扣减库存...");
            } finally {
                redisLock.unlock(lockKey, lockValue);
            }
        } else {
            System.out.println("获取锁超时");
        }
    }

    /**
     * 示例3: 使用任务封装(非阻塞)
     */
    public void example3_ExecuteWithLock() {
        String lockKey = "cache:refresh:userInfo";

        String result = redisLock.executeWithLock(lockKey, () -> {
            // 执行缓存刷新
            System.out.println("刷新用户缓存...");
            return "刷新成功";
        });

        if (result != null) {
            System.out.println("结果: " + result);
        } else {
            System.out.println("获取锁失败，使用旧缓存");
        }
    }

    /**
     * 示例4: 使用任务封装(阻塞)
     */
    public void example4_ExecuteWithLockBlocking() throws InterruptedException {
        String lockKey = "report:generate:daily";

        String result = redisLock.executeWithLockBlocking(
            lockKey,
            60,  // 锁过期时间60秒
            10,  // 等待超时10秒
            TimeUnit.SECONDS,
            () -> {
                // 生成报表
                System.out.println("生成日报...");
                return "报表生成完成";
            }
        );

        System.out.println(result != null ? result : "生成失败");
    }

    /**
     * 示例5: 锁续期
     */
    public void example5_RenewLock() throws InterruptedException {
        String lockKey = "task:longRunning:export";
        String lockValue = redisLock.tryLock(lockKey, 10, TimeUnit.SECONDS);

        if (lockValue != null) {
            try {
                // 执行长时间任务
                for (int i = 0; i < 5; i++) {
                    System.out.println("处理第 " + (i + 1) + " 批数据...");
                    Thread.sleep(3000);

                    // 每3秒续期一次，延长10秒
                    redisLock.renewLock(lockKey, lockValue, 10, TimeUnit.SECONDS);
                }
            } finally {
                redisLock.unlock(lockKey, lockValue);
            }
        }
    }

    /**
     * 示例6: 无返回值任务
     */
    public void example6_ExecuteVoid() {
        String lockKey = "notification:send:user789";

        boolean success = redisLock.executeWithLockVoid(lockKey, () -> {
            // 发送通知
            System.out.println("发送通知...");
        });

        if (!success) {
            System.out.println("通知发送失败，稍后重试");
        }
    }

    /**
     * 示例7: 防止重复提交
     */
    public String example7_PreventDuplicateSubmit(String userId, String orderId) {
        String lockKey = "submit:order:" + userId + ":" + orderId;

        return redisLock.executeWithLock(
            lockKey,
            5,  // 5秒内不允许重复提交
            TimeUnit.SECONDS,
            () -> {
                // 处理订单提交
                System.out.println("处理订单提交...");
                return "订单提交成功";
            }
        );
    }

    /**
     * 示例8: 定时任务防止并发执行
     */
    public void example8_ScheduledTaskLock() {
        String lockKey = "scheduled:task:dataSync";

        // 尝试获取锁，如果获取失败说明其他节点正在执行
        boolean executed = redisLock.executeWithLockVoid(
            lockKey,
            300,  // 任务预计执行5分钟
            TimeUnit.SECONDS,
            () -> {
                System.out.println("执行数据同步任务...");
                // 执行同步逻辑
            }
        );

        if (!executed) {
            System.out.println("其他节点正在执行该任务，跳过");
        }
    }
}
