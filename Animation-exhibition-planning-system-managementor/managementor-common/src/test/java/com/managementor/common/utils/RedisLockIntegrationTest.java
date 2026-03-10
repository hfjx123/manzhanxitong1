package com.managementor.common.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Redis分布式锁集成测试
 *
 * 需要Redis服务运行才能执行
 * 运行时添加JVM参数: -Dredis.integration.test=true
 *
 * @author managementor
 */
@SpringBootTest
@EnabledIfSystemProperty(named = "redis.integration.test", matches = "true")
@DisplayName("Redis分布式锁集成测试")
class RedisLockIntegrationTest {

    @Autowired
    private RedisLock redisLock;

    /**
     * 测试基本的锁获取和释放
     */
    @Test
    @DisplayName("集成测试-基本锁操作")
    void testBasicLockOperations() {
        String lockKey = "integration:test:basic";

        // 获取锁
        String lockValue = redisLock.tryLock(lockKey, 10, TimeUnit.SECONDS);
        assertNotNull(lockValue, "应该成功获取锁");

        // 尝试再次获取同一个锁(应该失败)
        String lockValue2 = redisLock.tryLock(lockKey, 10, TimeUnit.SECONDS);
        assertNull(lockValue2, "同一个锁不应该被重复获取");

        // 释放锁
        boolean unlocked = redisLock.unlock(lockKey, lockValue);
        assertTrue(unlocked, "应该成功释放锁");

        // 释放后应该可以再次获取
        String lockValue3 = redisLock.tryLock(lockKey, 10, TimeUnit.SECONDS);
        assertNotNull(lockValue3, "释放后应该可以再次获取锁");
        redisLock.unlock(lockKey, lockValue3);
    }

    /**
     * 测试锁的自动过期
     */
    @Test
    @DisplayName("集成测试-锁自动过期")
    void testLockExpiration() throws InterruptedException {
        String lockKey = "integration:test:expiration";

        // 获取锁，设置1秒过期
        String lockValue = redisLock.tryLock(lockKey, 1, TimeUnit.SECONDS);
        assertNotNull(lockValue, "应该成功获取锁");

        // 立即尝试获取(应该失败)
        String lockValue2 = redisLock.tryLock(lockKey, 1, TimeUnit.SECONDS);
        assertNull(lockValue2, "锁未过期时不应该获取成功");

        // 等待锁过期
        Thread.sleep(1500);

        // 过期后应该可以获取
        String lockValue3 = redisLock.tryLock(lockKey, 1, TimeUnit.SECONDS);
        assertNotNull(lockValue3, "锁过期后应该可以获取");
        redisLock.unlock(lockKey, lockValue3);
    }

    /**
     * 测试锁续期功能
     */
    @Test
    @DisplayName("集成测试-锁续期")
    void testLockRenewal() throws InterruptedException {
        String lockKey = "integration:test:renewal";

        // 获取锁，设置2秒过期
        String lockValue = redisLock.tryLock(lockKey, 2, TimeUnit.SECONDS);
        assertNotNull(lockValue, "应该成功获取锁");

        // 等待1秒后续期
        Thread.sleep(1000);
        boolean renewed = redisLock.renewLock(lockKey, lockValue, 3, TimeUnit.SECONDS);
        assertTrue(renewed, "应该成功续期");

        // 再等待2秒(原本应该过期，但续期后不应该过期)
        Thread.sleep(2000);

        // 尝试获取锁(应该失败，因为续期后锁还有效)
        String lockValue2 = redisLock.tryLock(lockKey, 1, TimeUnit.SECONDS);
        assertNull(lockValue2, "续期后锁仍然有效");

        // 释放锁
        redisLock.unlock(lockKey, lockValue);
    }

    /**
     * 测试并发场景下的互斥性
     */
    @Test
    @DisplayName("集成测试-并发互斥")
    void testConcurrentMutualExclusion() throws InterruptedException {
        String lockKey = "integration:test:concurrent";
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger failCount = new AtomicInteger(0);
        int threadCount = 10;
        CountDownLatch latch = new CountDownLatch(threadCount);

        // 启动多个线程同时尝试获取锁
        for (int i = 0; i < threadCount; i++) {
            new Thread(() -> {
                String lockValue = redisLock.tryLock(lockKey, 5, TimeUnit.SECONDS);
                if (lockValue != null) {
                    successCount.incrementAndGet();
                    try {
                        Thread.sleep(100); // 模拟业务处理
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        redisLock.unlock(lockKey, lockValue);
                    }
                } else {
                    failCount.incrementAndGet();
                }
                latch.countDown();
            }).start();
        }

        latch.await();

        // 只有一个线程应该成功获取锁
        assertEquals(1, successCount.get(), "只有一个线程应该成功获取锁");
        assertEquals(threadCount - 1, failCount.get(), "其他线程应该获取失败");
    }

    /**
     * 测试任务执行封装
     */
    @Test
    @DisplayName("集成测试-任务执行封装")
    void testExecuteWithLock() {
        String lockKey = "integration:test:execute";
        AtomicInteger counter = new AtomicInteger(0);

        // 第一次执行应该成功
        String result1 = redisLock.executeWithLock(lockKey, 5, TimeUnit.SECONDS, () -> {
            counter.incrementAndGet();
            return "success";
        });

        assertEquals("success", result1);
        assertEquals(1, counter.get());

        // 锁已释放，第二次执行也应该成功
        String result2 = redisLock.executeWithLock(lockKey, 5, TimeUnit.SECONDS, () -> {
            counter.incrementAndGet();
            return "success2";
        });

        assertEquals("success2", result2);
        assertEquals(2, counter.get());
    }

    /**
     * 测试阻塞获取锁
     */
    @Test
    @DisplayName("集成测试-阻塞获取锁")
    void testBlockingLock() throws InterruptedException {
        String lockKey = "integration:test:blocking";

        // 先获取锁
        String lockValue1 = redisLock.tryLock(lockKey, 2, TimeUnit.SECONDS);
        assertNotNull(lockValue1);

        // 在另一个线程中尝试阻塞获取锁
        Thread thread = new Thread(() -> {
            try {
                // 等待1秒后释放第一个锁
                Thread.sleep(1000);
                redisLock.unlock(lockKey, lockValue1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        thread.start();

        // 阻塞获取锁(应该在1秒后成功)
        long startTime = System.currentTimeMillis();
        String lockValue2 = redisLock.lock(lockKey, 5, 3, TimeUnit.SECONDS);
        long duration = System.currentTimeMillis() - startTime;

        assertNotNull(lockValue2, "应该成功获取锁");
        assertTrue(duration >= 1000, "应该等待至少1秒");
        assertTrue(duration < 2000, "不应该等待超过2秒");

        redisLock.unlock(lockKey, lockValue2);
        thread.join();
    }

    /**
     * 测试防止重复提交场景
     */
    @Test
    @DisplayName("集成测试-防止重复提交")
    void testPreventDuplicateSubmit() throws InterruptedException {
        String userId = "user123";
        String orderId = "order456";
        String lockKey = "submit:order:" + userId + ":" + orderId;
        AtomicInteger submitCount = new AtomicInteger(0);

        // 模拟快速连续提交
        CountDownLatch latch = new CountDownLatch(5);
        for (int i = 0; i < 5; i++) {
            new Thread(() -> {
                boolean success = redisLock.executeWithLockVoid(
                    lockKey,
                    3,
                    TimeUnit.SECONDS,
                    () -> {
                        submitCount.incrementAndGet();
                        try {
                            Thread.sleep(100); // 模拟处理时间
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                );
                latch.countDown();
            }).start();
        }

        latch.await();

        // 只有一次提交应该成功
        assertEquals(1, submitCount.get(), "只有一次提交应该成功");
    }

    /**
     * 测试长时间任务的锁续期
     */
    @Test
    @DisplayName("集成测试-长时间任务锁续期")
    void testLongRunningTaskWithRenewal() throws InterruptedException {
        String lockKey = "integration:test:longrunning";
        AtomicInteger renewalCount = new AtomicInteger(0);

        String lockValue = redisLock.tryLock(lockKey, 2, TimeUnit.SECONDS);
        assertNotNull(lockValue);

        // 模拟长时间任务，每秒续期一次
        for (int i = 0; i < 3; i++) {
            Thread.sleep(1000);
            boolean renewed = redisLock.renewLock(lockKey, lockValue, 2, TimeUnit.SECONDS);
            if (renewed) {
                renewalCount.incrementAndGet();
            }
        }

        assertEquals(3, renewalCount.get(), "应该成功续期3次");

        // 验证锁仍然有效
        String lockValue2 = redisLock.tryLock(lockKey, 1, TimeUnit.SECONDS);
        assertNull(lockValue2, "锁应该仍然有效");

        redisLock.unlock(lockKey, lockValue);
    }
}
