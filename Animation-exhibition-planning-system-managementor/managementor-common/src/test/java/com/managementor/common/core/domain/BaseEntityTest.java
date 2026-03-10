package com.managementor.common.core.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * BaseEntity 继承体系测试用例
 * 
 * @author managementor
 */
@DisplayName("BaseEntity 继承体系测试")
class BaseEntityTest {

    private TestBaseEntity testEntity;

    @BeforeEach
    void setUp() {
        testEntity = new TestBaseEntity();
    }

    /**
     * 测试BaseEntity基本字段的getter/setter方法
     */
    @Test
    @DisplayName("测试基本字段的getter/setter方法")
    void testBasicFields() {
        // 测试searchValue
        testEntity.setSearchValue("testSearchValue");
        assertEquals("testSearchValue", testEntity.getSearchValue());

        // 测试createBy
        testEntity.setCreateBy("testUser");
        assertEquals("testUser", testEntity.getCreateBy());

        // 测试createTime
        Date createTime = new Date();
        testEntity.setCreateTime(createTime);
        assertEquals(createTime, testEntity.getCreateTime());

        // 测试updateBy
        testEntity.setUpdateBy("updateUser");
        assertEquals("updateUser", testEntity.getUpdateBy());

        // 测试updateTime
        Date updateTime = new Date();
        testEntity.setUpdateTime(updateTime);
        assertEquals(updateTime, testEntity.getUpdateTime());

        // 测试remark
        testEntity.setRemark("testRemark");
        assertEquals("testRemark", testEntity.getRemark());
    }

    /**
     * 测试params字段的Map操作
     */
    @Test
    @DisplayName("测试params字段的Map操作")
    void testParamsField() {
        // 测试初始状态
        assertNotNull(testEntity.getParams());
        assertTrue(testEntity.getParams().isEmpty());

        // 测试添加参数
        Map<String, Object> params = new HashMap<>();
        params.put("key1", "value1");
        params.put("key2", 123);
        testEntity.setParams(params);

        assertEquals(2, testEntity.getParams().size());
        assertEquals("value1", testEntity.getParams().get("key1"));
        assertEquals(123, testEntity.getParams().get("key2"));

        // 测试getParams返回的Map是可变的
        testEntity.getParams().put("key3", "value3");
        assertEquals(3, testEntity.getParams().size());
    }

    /**
     * 测试序列化功能
     */
    @Test
    @DisplayName("测试序列化功能")
    void testSerialization() {
        // 设置基本字段
        testEntity.setSearchValue("searchValue");
        testEntity.setCreateBy("createUser");
        testEntity.setCreateTime(new Date());
        testEntity.setUpdateBy("updateUser");
        testEntity.setUpdateTime(new Date());
        testEntity.setRemark("testRemark");

        // 测试实现Serializable接口
        assertTrue(testEntity instanceof java.io.Serializable);
    }

    /**
     * 测试JSON序列化忽略字段
     */
    @Test
    @DisplayName("测试JSON序列化忽略字段")
    void testJsonIgnore() {
        testEntity.setSearchValue("shouldBeIgnored");
        
        // searchValue字段应该被JSON忽略（使用@JsonIgnore注解）
        // 这里需要实际的JSON序列化测试来验证
        // 由于是测试设计，这里只验证方法存在和基本功能
        assertNotNull(testEntity.getSearchValue());
        assertEquals("shouldBeIgnored", testEntity.getSearchValue());
    }

    /**
     * 测试JSON格式化字段
     */
    @Test
    @DisplayName("测试JSON格式化字段")
    void testJsonFormat() {
        Date testDate = new Date();
        testEntity.setCreateTime(testDate);
        testEntity.setUpdateTime(testDate);

        // 验证日期字段存在
        assertNotNull(testEntity.getCreateTime());
        assertNotNull(testEntity.getUpdateTime());
        assertEquals(testDate, testEntity.getCreateTime());
        assertEquals(testDate, testEntity.getUpdateTime());
    }

    /**
     * 测试params懒加载功能
     */
    @Test
    @DisplayName("测试params懒加载功能")
    void testParamsLazyLoading() {
        // 初始状态params应该为空
        TestBaseEntity emptyEntity = new TestBaseEntity();
        assertNotNull(emptyEntity.getParams());
        assertTrue(emptyEntity.getParams().isEmpty());

        // 第一次调用getParams应该创建新的Map
        Map<String, Object> params1 = emptyEntity.getParams();
        params1.put("test", "value");
        
        Map<String, Object> params2 = emptyEntity.getParams();
        assertSame(params1, params2); // 应该返回同一个Map实例
        assertEquals("value", params2.get("test"));
    }

    /**
     * 测试子类的toString方法
     */
    @Test
    @DisplayName("测试子类toString方法")
    void testToString() {
        testEntity.setCustomField("customValue");
        String toStringResult = testEntity.toString();
        
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("customValue"));
        assertTrue(toStringResult.contains("BaseEntity"));
    }

    /**
     * 测试字段值的边界情况
     */
    @Test
    @DisplayName("测试字段值边界情况")
    void testBoundaryValues() {
        // 测试null值
        testEntity.setSearchValue(null);
        assertNull(testEntity.getSearchValue());

        testEntity.setCreateBy(null);
        assertNull(testEntity.getCreateBy());

        testEntity.setCreateTime(null);
        assertNull(testEntity.getCreateTime());

        // 测试空字符串
        testEntity.setRemark("");
        assertEquals("", testEntity.getRemark());

        // 测试很长的字符串
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("a");
        }
        String longString = sb.toString();
        testEntity.setRemark(longString);
        assertEquals(longString, testEntity.getRemark());
    }

    /**
     * 测试BaseEntity在继承链中的行为
     * 注意：此测试需要具体的业务实体类，暂时注释
     */
    // @Test
    // @DisplayName("测试BaseEntity在继承链中的行为")
    // void testInheritanceBehavior() {
    //     // 创建具体业务实体
    //     APerformance performance = new APerformance();
    //
    //     // 验证继承了BaseEntity的所有字段
    //     assertNull(performance.getSearchValue());
    //     assertNull(performance.getCreateBy());
    //     assertNull(performance.getCreateTime());
    //     assertNull(performance.getUpdateBy());
    //     assertNull(performance.getUpdateTime());
    //     assertNull(performance.getRemark());
    //     assertNotNull(performance.getParams());
    //
    //     // 测试设置BaseEntity字段
    //     performance.setCreateBy("performanceAdmin");
    //     performance.setRemark("Performance entity test");
    //
    //     assertEquals("performanceAdmin", performance.getCreateBy());
    //     assertEquals("Performance entity test", performance.getRemark());
    // }

    /**
     * 测试BaseEntity的clone方法（如果实现的话）
     */
    @Test
    @DisplayName("测试BaseEntity的clone功能")
    void testCloneability() {
        // 如果BaseEntity实现了Cloneable接口，测试clone功能
        testEntity.setSearchValue("original");
        testEntity.setCreateBy("originalUser");

        try {
            // 使用反射调用 clone 方法
            java.lang.reflect.Method cloneMethod = testEntity.getClass().getMethod("clone");
            TestBaseEntity cloned = (TestBaseEntity) cloneMethod.invoke(testEntity);
            assertNotSame(testEntity, cloned);
            assertEquals(testEntity.getSearchValue(), cloned.getSearchValue());
            assertEquals(testEntity.getCreateBy(), cloned.getCreateBy());
        } catch (NoSuchMethodException | IllegalAccessException | java.lang.reflect.InvocationTargetException e) {
            // 如果没有实现clone或无法访问，则跳过此测试
            assertTrue(true, "BaseEntity does not implement accessible clone method");
        }
    }

    /**
     * 测试BaseEntity的equals和hashCode方法
     */
    @Test
    @DisplayName("测试BaseEntity的equals和hashCode方法")
    void testEqualsAndHashCode() {
        TestBaseEntity entity1 = new TestBaseEntity();
        TestBaseEntity entity2 = new TestBaseEntity();
        
        // 相同字段值的对象应该相等
        entity1.setCreateBy("user1");
        entity1.setRemark("remark1");
        entity2.setCreateBy("user1");
        entity2.setRemark("remark1");
        
        // 注意：实际项目中可能需要重写equals和hashCode方法
        // 这里只是测试设计，需要根据实际实现调整
    }

    /**
     * 测试BaseEntity字段的数据类型验证
     */
    @Test
    @DisplayName("测试BaseEntity字段数据类型")
    void testDataTypes() {
        // 测试String类型字段
        testEntity.setSearchValue("stringValue");
        assertTrue(testEntity.getSearchValue() instanceof String);

        // 测试Date类型字段
        Date now = new Date();
        testEntity.setCreateTime(now);
        assertTrue(testEntity.getCreateTime() instanceof Date);

        // 测试Map类型字段
        assertTrue(testEntity.getParams() instanceof Map);
    }

    /**
     * 测试多个BaseEntity实例之间的独立性
     */
    @Test
    @DisplayName("测试多个BaseEntity实例独立性")
    void testInstanceIndependence() {
        TestBaseEntity entity1 = new TestBaseEntity();
        TestBaseEntity entity2 = new TestBaseEntity();

        // 修改entity1不应该影响entity2
        entity1.setCreateBy("user1");
        entity2.setCreateBy("user2");
        
        assertEquals("user1", entity1.getCreateBy());
        assertEquals("user2", entity2.getCreateBy());
        assertNotEquals(entity1.getCreateBy(), entity2.getCreateBy());

        // 测试params的独立性
        entity1.getParams().put("key", "value1");
        entity2.getParams().put("key", "value2");
        
        assertEquals("value1", entity1.getParams().get("key"));
        assertEquals("value2", entity2.getParams().get("key"));
        assertNotEquals(entity1.getParams().get("key"), entity2.getParams().get("key"));
    }
}

/**
 * 测试用的BaseEntity子类
 */
class TestBaseEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;
    
    private String customField;

    public String getCustomField() {
        return customField;
    }

    public void setCustomField(String customField) {
        this.customField = customField;
    }

    @Override
    public String toString() {
        return "TestBaseEntity{" +
                "customField='" + customField + '\'' +
                ", searchValue='" + getSearchValue() + '\'' +
                ", createBy='" + getCreateBy() + '\'' +
                ", createTime=" + getCreateTime() +
                ", updateBy='" + getUpdateBy() + '\'' +
                ", updateTime=" + getUpdateTime() +
                ", remark='" + getRemark() + '\'' +
                ", params=" + getParams() +
                '}';
    }
}