package com.managementor.common.utils;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Redis分布式锁集成测试配置
 *
 * @author managementor
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.managementor.common")
public class RedisLockTestConfiguration {
}
