package com.managementor.common.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * Redis分布式锁工具类
 *
 * 功能特性:
 * - 使用Redis SETNX命令实现原子性锁获取
 * - 支持锁过期时间设置，防止死锁
 * - 提供阻塞和非阻塞两种获取锁方式
 * - 支持锁续期功能
 * - 提供任务执行封装，自动管理锁的获取和释放
 *
 * @author managementor
 */
@Component
public class RedisLock {

    private static final Logger log = LoggerFactory.getLogger(RedisLock.class);

    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;

    /** 默认锁过期时间(秒) */
    private static final long DEFAULT_EXPIRE_TIME = 30;

    /** 默认获取锁超时时间(秒) */
    private static final long DEFAULT_TIMEOUT = 5;

    /** 锁key前缀 */
    private static final String LOCK_PREFIX = "distributed:lock:";

    /**
     * 尝试获取锁(非阻塞)
     *
     * @param lockKey 锁的key
     * @return 锁标识(用于释放锁)，获取失败返回null
     */
    public String tryLock(String lockKey) {
        return tryLock(lockKey, DEFAULT_EXPIRE_TIME, TimeUnit.SECONDS);
    }

    /**
     * 尝试获取锁(非阻塞)
     *
     * @param lockKey 锁的key
     * @param expireTime 锁过期时间
     * @param timeUnit 时间单位
     * @return 锁标识(用于释放锁)，获取失败返回null
     */
    public String tryLock(String lockKey, long expireTime, TimeUnit timeUnit) {
        String lockValue = UUID.randomUUID().toString();
        String fullKey = LOCK_PREFIX + lockKey;

        Boolean success = redisTemplate.opsForValue().setIfAbsent(fullKey, lockValue, expireTime, timeUnit);

        if (Boolean.TRUE.equals(success)) {
            log.debug("成功获取锁: {}, 锁标识: {}", lockKey, lockValue);
            return lockValue;
        }

        log.debug("获取锁失败: {}", lockKey);
        return null;
    }

    /**
     * 获取锁(阻塞)
     *
     * @param lockKey 锁的key
     * @return 锁标识(用于释放锁)
     * @throws InterruptedException 等待被中断
     */
    public String lock(String lockKey) throws InterruptedException {
        return lock(lockKey, DEFAULT_EXPIRE_TIME, DEFAULT_TIMEOUT, TimeUnit.SECONDS);
    }

    /**
     * 获取锁(阻塞)
     *
     * @param lockKey 锁的key
     * @param expireTime 锁过期时间
     * @param timeout 获取锁超时时间
     * @param timeUnit 时间单位
     * @return 锁标识(用于释放锁)，超时返回null
     * @throws InterruptedException 等待被中断
     */
    public String lock(String lockKey, long expireTime, long timeout, TimeUnit timeUnit) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        long timeoutMillis = timeUnit.toMillis(timeout);

        while (true) {
            String lockValue = tryLock(lockKey, expireTime, timeUnit);
            if (lockValue != null) {
                return lockValue;
            }

            // 检查是否超时
            if (System.currentTimeMillis() - startTime >= timeoutMillis) {
                log.warn("获取锁超时: {}, 超时时间: {}ms", lockKey, timeoutMillis);
                return null;
            }

            // 短暂休眠后重试
            Thread.sleep(50);
        }
    }

    /**
     * 释放锁
     *
     * @param lockKey 锁的key
     * @param lockValue 锁标识
     * @return 是否释放成功
     */
    public boolean unlock(String lockKey, String lockValue) {
        if (lockValue == null) {
            return false;
        }

        String fullKey = LOCK_PREFIX + lockKey;
        Object currentValue = redisTemplate.opsForValue().get(fullKey);

        // 只有锁标识匹配才能释放，防止误删其他线程的锁
        if (lockValue.equals(currentValue)) {
            Boolean deleted = redisTemplate.delete(fullKey);
            log.debug("释放锁: {}, 锁标识: {}, 结果: {}", lockKey, lockValue, deleted);
            return Boolean.TRUE.equals(deleted);
        }

        log.warn("释放锁失败，锁标识不匹配: {}, 期望: {}, 实际: {}", lockKey, lockValue, currentValue);
        return false;
    }

    /**
     * 续期锁
     *
     * @param lockKey 锁的key
     * @param lockValue 锁标识
     * @param expireTime 新的过期时间
     * @param timeUnit 时间单位
     * @return 是否续期成功
     */
    public boolean renewLock(String lockKey, String lockValue, long expireTime, TimeUnit timeUnit) {
        if (lockValue == null) {
            return false;
        }

        String fullKey = LOCK_PREFIX + lockKey;
        Object currentValue = redisTemplate.opsForValue().get(fullKey);

        // 只有锁标识匹配才能续期
        if (lockValue.equals(currentValue)) {
            Boolean renewed = redisTemplate.expire(fullKey, expireTime, timeUnit);
            log.debug("续期锁: {}, 锁标识: {}, 新过期时间: {}{}",  lockKey, lockValue, expireTime, timeUnit);
            return Boolean.TRUE.equals(renewed);
        }

        log.warn("续期锁失败，锁标识不匹配: {}", lockKey);
        return false;
    }

    /**
     * 执行带锁的任务(非阻塞)
     *
     * @param lockKey 锁的key
     * @param task 要执行的任务
     * @param <T> 返回值类型
     * @return 任务执行结果，获取锁失败返回null
     */
    public <T> T executeWithLock(String lockKey, Supplier<T> task) {
        return executeWithLock(lockKey, DEFAULT_EXPIRE_TIME, TimeUnit.SECONDS, task);
    }

    /**
     * 执行带锁的任务(非阻塞)
     *
     * @param lockKey 锁的key
     * @param expireTime 锁过期时间
     * @param timeUnit 时间单位
     * @param task 要执行的任务
     * @param <T> 返回值类型
     * @return 任务执行结果，获取锁失败返回null
     */
    public <T> T executeWithLock(String lockKey, long expireTime, TimeUnit timeUnit, Supplier<T> task) {
        String lockValue = tryLock(lockKey, expireTime, timeUnit);
        if (lockValue == null) {
            log.warn("获取锁失败，任务未执行: {}", lockKey);
            return null;
        }

        try {
            log.debug("开始执行带锁任务: {}", lockKey);
            return task.get();
        } finally {
            unlock(lockKey, lockValue);
            log.debug("完成带锁任务: {}", lockKey);
        }
    }

    /**
     * 执行带锁的任务(阻塞)
     *
     * @param lockKey 锁的key
     * @param task 要执行的任务
     * @param <T> 返回值类型
     * @return 任务执行结果
     * @throws InterruptedException 等待被中断
     */
    public <T> T executeWithLockBlocking(String lockKey, Supplier<T> task) throws InterruptedException {
        return executeWithLockBlocking(lockKey, DEFAULT_EXPIRE_TIME, DEFAULT_TIMEOUT, TimeUnit.SECONDS, task);
    }

    /**
     * 执行带锁的任务(阻塞)
     *
     * @param lockKey 锁的key
     * @param expireTime 锁过期时间
     * @param timeout 获取锁超时时间
     * @param timeUnit 时间单位
     * @param task 要执行的任务
     * @param <T> 返回值类型
     * @return 任务执行结果，获取锁超时返回null
     * @throws InterruptedException 等待被中断
     */
    public <T> T executeWithLockBlocking(String lockKey, long expireTime, long timeout, TimeUnit timeUnit, Supplier<T> task) throws InterruptedException {
        String lockValue = lock(lockKey, expireTime, timeout, timeUnit);
        if (lockValue == null) {
            log.warn("获取锁超时，任务未执行: {}", lockKey);
            return null;
        }

        try {
            log.debug("开始执行带锁任务(阻塞): {}", lockKey);
            return task.get();
        } finally {
            unlock(lockKey, lockValue);
            log.debug("完成带锁任务(阻塞): {}", lockKey);
        }
    }

    /**
     * 执行带锁的任务，无返回值(非阻塞)
     *
     * @param lockKey 锁的key
     * @param task 要执行的任务
     * @return 是否成功执行
     */
    public boolean executeWithLockVoid(String lockKey, Runnable task) {
        return executeWithLockVoid(lockKey, DEFAULT_EXPIRE_TIME, TimeUnit.SECONDS, task);
    }

    /**
     * 执行带锁的任务，无返回值(非阻塞)
     *
     * @param lockKey 锁的key
     * @param expireTime 锁过期时间
     * @param timeUnit 时间单位
     * @param task 要执行的任务
     * @return 是否成功执行
     */
    public boolean executeWithLockVoid(String lockKey, long expireTime, TimeUnit timeUnit, Runnable task) {
        String lockValue = tryLock(lockKey, expireTime, timeUnit);
        if (lockValue == null) {
            log.warn("获取锁失败，任务未执行: {}", lockKey);
            return false;
        }

        try {
            log.debug("开始执行带锁任务: {}", lockKey);
            task.run();
            return true;
        } finally {
            unlock(lockKey, lockValue);
            log.debug("完成带锁任务: {}", lockKey);
        }
    }
}
