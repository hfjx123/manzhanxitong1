package com.managementor.common.controller;

import com.managementor.common.core.domain.AjaxResult;
import com.managementor.common.utils.RedisLock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.TimeUnit;

/**
 * Redis分布式锁演示控制器
 *
 * @author managementor
 */
@RestController
@RequestMapping("/demo/lock")
public class RedisLockDemoController {

    @Autowired
    private RedisLock redisLock;

    /**
     * 演示1: 防止重复提交
     */
    @PostMapping("/submit/{orderId}")
    public AjaxResult submitOrder(@PathVariable String orderId) {
        String lockKey = "order:submit:" + orderId;

        String result = redisLock.executeWithLock(
            lockKey,
            5,  // 5秒内不允许重复提交
            TimeUnit.SECONDS,
            () -> {
                // 模拟订单处理
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return "订单 " + orderId + " 提交成功";
            }
        );

        if (result != null) {
            return AjaxResult.success(result);
        } else {
            return AjaxResult.error("订单正在处理中，请勿重复提交");
        }
    }

    /**
     * 演示2: 库存扣减
     */
    @PostMapping("/inventory/deduct")
    public AjaxResult deductInventory(@RequestParam String productId, @RequestParam Integer quantity) {
        String lockKey = "inventory:deduct:" + productId;

        try {
            String result = redisLock.executeWithLockBlocking(
                lockKey,
                10,  // 锁过期时间10秒
                5,   // 等待超时5秒
                TimeUnit.SECONDS,
                () -> {
                    // 模拟库存扣减逻辑
                    // 1. 查询当前库存
                    // 2. 检查库存是否充足
                    // 3. 扣减库存
                    // 4. 记录扣减日志
                    return "成功扣减商品 " + productId + " 库存 " + quantity + " 件";
                }
            );

            if (result != null) {
                return AjaxResult.success(result);
            } else {
                return AjaxResult.error("库存扣减失败，请稍后重试");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return AjaxResult.error("操作被中断");
        }
    }

    /**
     * 演示3: 缓存刷新(防止缓存击穿)
     */
    @PostMapping("/cache/refresh/{cacheKey}")
    public AjaxResult refreshCache(@PathVariable String cacheKey) {
        String lockKey = "cache:refresh:" + cacheKey;

        String result = redisLock.executeWithLock(
            lockKey,
            30,  // 缓存刷新预计30秒
            TimeUnit.SECONDS,
            () -> {
                // 模拟从数据库加载数据并更新缓存
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return "缓存 " + cacheKey + " 刷新成功";
            }
        );

        if (result != null) {
            return AjaxResult.success(result);
        } else {
            return AjaxResult.warn("缓存正在刷新中，使用旧缓存");
        }
    }

    /**
     * 演示4: 手动管理锁
     */
    @PostMapping("/manual/lock")
    public AjaxResult manualLockDemo(@RequestParam String resourceId) {
        String lockKey = "resource:access:" + resourceId;
        String lockValue = null;

        try {
            // 尝试获取锁
            lockValue = redisLock.tryLock(lockKey, 30, TimeUnit.SECONDS);

            if (lockValue == null) {
                return AjaxResult.error("资源正在被其他用户访问");
            }

            // 执行业务逻辑
            Thread.sleep(5000);

            // 如果任务时间较长，可以续期
            boolean renewed = redisLock.renewLock(lockKey, lockValue, 30, TimeUnit.SECONDS);
            if (renewed) {
                // 继续执行
                Thread.sleep(5000);
            }

            return AjaxResult.success("资源访问成功");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return AjaxResult.error("操作被中断");
        } finally {
            // 确保释放锁
            if (lockValue != null) {
                redisLock.unlock(lockKey, lockValue);
            }
        }
    }

    /**
     * 演示5: 测试锁的互斥性
     */
    @GetMapping("/test/mutex/{lockKey}")
    public AjaxResult testMutex(@PathVariable String lockKey) {
        String fullLockKey = "test:mutex:" + lockKey;

        String lockValue = redisLock.tryLock(fullLockKey, 10, TimeUnit.SECONDS);

        if (lockValue != null) {
            try {
                // 持有锁5秒
                Thread.sleep(5000);
                return AjaxResult.success("成功获取锁并持有5秒");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return AjaxResult.error("操作被中断");
            } finally {
                redisLock.unlock(fullLockKey, lockValue);
            }
        } else {
            return AjaxResult.error("锁已被占用");
        }
    }
}
