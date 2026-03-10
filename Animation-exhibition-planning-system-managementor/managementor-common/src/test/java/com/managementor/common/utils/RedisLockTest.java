package com.managementor.common.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Redis分布式锁测试类
 *
 * @author managementor
 */
@DisplayName("Redis分布式锁测试")
class RedisLockTest {

    @Mock
    private RedisTemplate<Object, Object> redisTemplate;

    @Mock
    private ValueOperations<Object, Object> valueOperations;

    @InjectMocks
    private RedisLock redisLock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
    }

    /**
     * 测试非阻塞获取锁成功
     */
    @Test
    @DisplayName("测试tryLock成功获取锁")
    void testTryLockSuccess() {
        String lockKey = "test:lock:1";
        when(valueOperations.setIfAbsent(anyString(), anyString(), anyLong(), any(TimeUnit.class)))
                .thenReturn(true);

        String lockValue = redisLock.tryLock(lockKey);

        assertNotNull(lockValue);
        verify(valueOperations).setIfAbsent(
                eq("distributed:lock:" + lockKey),
                anyString(),
                eq(30L),
                eq(TimeUnit.SECONDS)
        );
    }

    /**
     * 测试非阻塞获取锁失败
     */
    @Test
    @DisplayName("测试tryLock获取锁失败")
    void testTryLockFailure() {
        String lockKey = "test:lock:2";
        when(valueOperations.setIfAbsent(anyString(), anyString(), anyLong(), any(TimeUnit.class)))
                .thenReturn(false);

        String lockValue = redisLock.tryLock(lockKey);

        assertNull(lockValue);
    }

    /**
     * 测试自定义过期时间获取锁
     */
    @Test
    @DisplayName("测试tryLock自定义过期时间")
    void testTryLockWithCustomExpireTime() {
        String lockKey = "test:lock:3";
        when(valueOperations.setIfAbsent(anyString(), anyString(), anyLong(), any(TimeUnit.class)))
                .thenReturn(true);

        String lockValue = redisLock.tryLock(lockKey, 60, TimeUnit.SECONDS);

        assertNotNull(lockValue);
        verify(valueOperations).setIfAbsent(
                eq("distributed:lock:" + lockKey),
                anyString(),
                eq(60L),
                eq(TimeUnit.SECONDS)
        );
    }

    /**
     * 测试释放锁成功
     */
    @Test
    @DisplayName("测试unlock成功释放锁")
    void testUnlockSuccess() {
        String lockKey = "test:lock:4";
        String lockValue = "test-lock-value";
        String fullKey = "distributed:lock:" + lockKey;

        when(valueOperations.get(fullKey)).thenReturn(lockValue);
        when(redisTemplate.delete(fullKey)).thenReturn(true);

        boolean result = redisLock.unlock(lockKey, lockValue);

        assertTrue(result);
        verify(redisTemplate).delete(fullKey);
    }

    /**
     * 测试释放锁失败(锁标识不匹配)
     */
    @Test
    @DisplayName("测试unlock锁标识不匹配")
    void testUnlockMismatch() {
        String lockKey = "test:lock:5";
        String lockValue = "test-lock-value";
        String differentValue = "different-value";
        String fullKey = "distributed:lock:" + lockKey;

        when(valueOperations.get(fullKey)).thenReturn(differentValue);

        boolean result = redisLock.unlock(lockKey, lockValue);

        assertFalse(result);
        verify(redisTemplate, never()).delete(fullKey);
    }

    /**
     * 测试释放锁时lockValue为null
     */
    @Test
    @DisplayName("测试unlock时lockValue为null")
    void testUnlockWithNullValue() {
        String lockKey = "test:lock:6";

        boolean result = redisLock.unlock(lockKey, null);

        assertFalse(result);
        verify(redisTemplate, never()).delete(anyString());
    }

    /**
     * 测试续期锁成功
     */
    @Test
    @DisplayName("测试renewLock成功续期")
    void testRenewLockSuccess() {
        String lockKey = "test:lock:7";
        String lockValue = "test-lock-value";
        String fullKey = "distributed:lock:" + lockKey;

        when(valueOperations.get(fullKey)).thenReturn(lockValue);
        when(redisTemplate.expire(fullKey, 60L, TimeUnit.SECONDS)).thenReturn(true);

        boolean result = redisLock.renewLock(lockKey, lockValue, 60, TimeUnit.SECONDS);

        assertTrue(result);
        verify(redisTemplate).expire(fullKey, 60L, TimeUnit.SECONDS);
    }

    /**
     * 测试续期锁失败(锁标识不匹配)
     */
    @Test
    @DisplayName("测试renewLock锁标识不匹配")
    void testRenewLockMismatch() {
        String lockKey = "test:lock:8";
        String lockValue = "test-lock-value";
        String differentValue = "different-value";
        String fullKey = "distributed:lock:" + lockKey;

        when(valueOperations.get(fullKey)).thenReturn(differentValue);

        boolean result = redisLock.renewLock(lockKey, lockValue, 60, TimeUnit.SECONDS);

        assertFalse(result);
        verify(redisTemplate, never()).expire(anyString(), anyLong(), any(TimeUnit.class));
    }

    /**
     * 测试执行带锁任务成功
     */
    @Test
    @DisplayName("测试executeWithLock成功执行")
    void testExecuteWithLockSuccess() {
        String lockKey = "test:lock:9";
        String fullKey = "distributed:lock:" + lockKey;

        // 使用Answer来捕获实际设置的锁值
        when(valueOperations.setIfAbsent(eq(fullKey), anyString(), anyLong(), any(TimeUnit.class)))
                .thenAnswer(invocation -> {
                    String capturedLockValue = invocation.getArgument(1);
                    when(valueOperations.get(fullKey)).thenReturn(capturedLockValue);
                    return true;
                });
        when(redisTemplate.delete(fullKey)).thenReturn(true);

        AtomicInteger counter = new AtomicInteger(0);
        String result = redisLock.executeWithLock(lockKey, () -> {
            counter.incrementAndGet();
            return "success";
        });

        assertEquals("success", result);
        assertEquals(1, counter.get());
        verify(redisTemplate).delete(fullKey);
    }

    /**
     * 测试执行带锁任务失败(获取锁失败)
     */
    @Test
    @DisplayName("测试executeWithLock获取锁失败")
    void testExecuteWithLockFailure() {
        String lockKey = "test:lock:10";

        when(valueOperations.setIfAbsent(anyString(), anyString(), anyLong(), any(TimeUnit.class)))
                .thenReturn(false);

        AtomicInteger counter = new AtomicInteger(0);
        String result = redisLock.executeWithLock(lockKey, () -> {
            counter.incrementAndGet();
            return "success";
        });

        assertNull(result);
        assertEquals(0, counter.get());
    }

    /**
     * 测试执行带锁任务(无返回值)成功
     */
    @Test
    @DisplayName("测试executeWithLockVoid成功执行")
    void testExecuteWithLockVoidSuccess() {
        String lockKey = "test:lock:11";
        String fullKey = "distributed:lock:" + lockKey;

        // 使用Answer来捕获实际设置的锁值
        when(valueOperations.setIfAbsent(eq(fullKey), anyString(), anyLong(), any(TimeUnit.class)))
                .thenAnswer(invocation -> {
                    String capturedLockValue = invocation.getArgument(1);
                    when(valueOperations.get(fullKey)).thenReturn(capturedLockValue);
                    return true;
                });
        when(redisTemplate.delete(fullKey)).thenReturn(true);

        AtomicInteger counter = new AtomicInteger(0);
        boolean result = redisLock.executeWithLockVoid(lockKey, counter::incrementAndGet);

        assertTrue(result);
        assertEquals(1, counter.get());
    }

    /**
     * 测试执行带锁任务(无返回值)失败
     */
    @Test
    @DisplayName("测试executeWithLockVoid获取锁失败")
    void testExecuteWithLockVoidFailure() {
        String lockKey = "test:lock:12";

        when(valueOperations.setIfAbsent(anyString(), anyString(), anyLong(), any(TimeUnit.class)))
                .thenReturn(false);

        AtomicInteger counter = new AtomicInteger(0);
        boolean result = redisLock.executeWithLockVoid(lockKey, counter::incrementAndGet);

        assertFalse(result);
        assertEquals(0, counter.get());
    }

    /**
     * 测试任务执行异常时仍能释放锁
     */
    @Test
    @DisplayName("测试任务异常时释放锁")
    void testExecuteWithLockExceptionHandling() {
        String lockKey = "test:lock:13";
        String fullKey = "distributed:lock:" + lockKey;

        // 使用Answer来捕获实际设置的锁值
        when(valueOperations.setIfAbsent(eq(fullKey), anyString(), anyLong(), any(TimeUnit.class)))
                .thenAnswer(invocation -> {
                    String capturedLockValue = invocation.getArgument(1);
                    when(valueOperations.get(fullKey)).thenReturn(capturedLockValue);
                    return true;
                });
        when(redisTemplate.delete(fullKey)).thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            redisLock.executeWithLock(lockKey, () -> {
                throw new RuntimeException("Test exception");
            });
        });

        // 验证即使任务抛出异常，锁仍然被释放
        verify(redisTemplate).delete(fullKey);
    }

    /**
     * 测试并发场景下的锁互斥性
     */
    @Test
    @DisplayName("测试并发场景下的锁互斥")
    void testConcurrentLockMutualExclusion() throws InterruptedException {
        String lockKey = "test:lock:concurrent";
        AtomicInteger counter = new AtomicInteger(0);
        CountDownLatch latch = new CountDownLatch(2);

        // 模拟第一个线程获取锁成功
        when(valueOperations.setIfAbsent(anyString(), anyString(), anyLong(), any(TimeUnit.class)))
                .thenReturn(true)  // 第一次调用返回true
                .thenReturn(false); // 第二次调用返回false

        Thread thread1 = new Thread(() -> {
            String lockValue = redisLock.tryLock(lockKey);
            if (lockValue != null) {
                counter.incrementAndGet();
            }
            latch.countDown();
        });

        Thread thread2 = new Thread(() -> {
            String lockValue = redisLock.tryLock(lockKey);
            if (lockValue != null) {
                counter.incrementAndGet();
            }
            latch.countDown();
        });

        thread1.start();
        thread2.start();
        latch.await();

        // 只有一个线程应该成功获取锁
        assertEquals(1, counter.get());
    }

    /**
     * 测试锁的key前缀
     */
    @Test
    @DisplayName("测试锁key前缀正确")
    void testLockKeyPrefix() {
        String lockKey = "mylock";
        when(valueOperations.setIfAbsent(anyString(), anyString(), anyLong(), any(TimeUnit.class)))
                .thenReturn(true);

        redisLock.tryLock(lockKey);

        verify(valueOperations).setIfAbsent(
                eq("distributed:lock:mylock"),
                anyString(),
                anyLong(),
                any(TimeUnit.class)
        );
    }
}
