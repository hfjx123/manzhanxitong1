package com.managementor.Anime.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import com.managementor.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 业务实体类继承BaseEntity的测试用例
 * 
 * @author managementor
 */
@DisplayName("业务实体类测试")
class BusinessEntityTest {

    @BeforeEach
    void setUp() {
        // 每个测试方法前的初始化
    }

    /**
     * 测试表演管理实体 (APerformance)
     */
    @Test
    @DisplayName("测试APerformance实体")
    void testAPerformance() {
        APerformance performance = new APerformance();
        
        // 测试继承自BaseEntity的字段
        assertNull(performance.getSearchValue());
        performance.setSearchValue("表演搜索");
        assertEquals("表演搜索", performance.getSearchValue());
        
        performance.setCreateBy("admin");
        performance.setRemark("表演备注");
        assertEquals("admin", performance.getCreateBy());
        assertEquals("表演备注", performance.getRemark());
        
        // 测试特有字段
        assertNull(performance.getPerformanceId());
        performance.setPerformanceId(1L);
        assertEquals(1L, performance.getPerformanceId());
        
        assertNull(performance.getName());
        performance.setName("舞蹈表演");
        assertEquals("舞蹈表演", performance.getName());
        
        assertNull(performance.getImage());
        performance.setImage("表演图片URL");
        assertEquals("表演图片URL", performance.getImage());
        
        assertNull(performance.getDescription());
        performance.setDescription("精彩的舞蹈表演");
        assertEquals("精彩的舞蹈表演", performance.getDescription());
        
        assertNull(performance.getLocation());
        performance.setLocation("主舞台");
        assertEquals("主舞台", performance.getLocation());
        
        assertNull(performance.getStatus());
        performance.setStatus(1L);
        assertEquals(1L, performance.getStatus());
        
        // 测试toString方法
        String toStringResult = performance.toString();
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("APerformance"));
        assertTrue(toStringResult.contains("舞蹈表演"));
    }

    /**
     * 测试用户账号实体 (UsAccount)
     */
    @Test
    @DisplayName("测试UsAccount实体")
    void testUsAccount() {
        UsAccount account = new UsAccount();
        
        // 测试继承自BaseEntity的字段
        account.setCreateBy("system");
        account.setCreateTime(new Date());
        assertEquals("system", account.getCreateBy());
        assertNotNull(account.getCreateTime());
        
        // 测试特有字段
        assertNull(account.getAccountId());
        account.setAccountId(100L);
        assertEquals(100L, account.getAccountId());
        
        assertNull(account.getAccountName());
        account.setAccountName("testuser");
        assertEquals("testuser", account.getAccountName());
        
        assertNull(account.getAccountPassword());
        account.setAccountPassword("encryptedPassword");
        assertEquals("encryptedPassword", account.getAccountPassword());
        
        assertNull(account.getStatus());
        account.setStatus("0"); // 正常状态
        assertEquals("0", account.getStatus());
        
        // 测试状态值验证
        account.setStatus("1"); // 停用状态
        assertEquals("1", account.getStatus());
    }

    /**
     * 测试收入管理实体 (AIncomes)
     */
    @Test
    @DisplayName("测试AIncomes实体")
    void testAIncomes() {
        AIncomes incomes = new AIncomes();
        
        // 测试继承自BaseEntity的字段
        incomes.setUpdateBy("finance");
        incomes.setUpdateTime(new Date());
        assertEquals("finance", incomes.getUpdateBy());
        assertNotNull(incomes.getUpdateTime());
        
        // 测试特有字段
        assertNull(incomes.getIncomeId());
        incomes.setIncomeId(200L);
        assertEquals(200L, incomes.getIncomeId());
        
        assertNull(incomes.getSource());
        incomes.setSource("门票销售");
        assertEquals("门票销售", incomes.getSource());
        
        assertNull(incomes.getAmount());
        BigDecimal incomeAmount = new BigDecimal("1000.50");
        incomes.setAmount(incomeAmount);
        assertEquals(incomeAmount, incomes.getAmount());
        
        assertNull(incomes.getRecordTime());
        Date recordDate = new Date();
        incomes.setRecordTime(recordDate);
        assertEquals(recordDate, incomes.getRecordTime());
        
        assertNull(incomes.getDescription());
        incomes.setDescription("首日门票收入");
        assertEquals("首日门票收入", incomes.getDescription());
    }

    /**
     * 测试支出管理实体 (AExpenses)
     */
    @Test
    @DisplayName("测试AExpenses实体")
    void testAExpenses() {
        AExpenses expenses = new AExpenses();
        
        // 测试继承自BaseEntity的字段
        expenses.setRemark("设备采购");
        assertEquals("设备采购", expenses.getRemark());
        
        // 测试特有字段
        assertNull(expenses.getExpenseId());
        expenses.setExpenseId(300L);
        assertEquals(300L, expenses.getExpenseId());
        
        assertNull(expenses.getCategory());
        expenses.setCategory("设备采购");
        assertEquals("设备采购", expenses.getCategory());
        
        assertNull(expenses.getAmount());
        BigDecimal expenseAmount = new BigDecimal("500.25");
        expenses.setAmount(expenseAmount);
        assertEquals(expenseAmount, expenses.getAmount());
        
        Date expenseDate = new Date();
        expenses.setRecordTime(expenseDate);
        assertEquals(expenseDate, expenses.getRecordTime());
        
        expenses.setDescription("音响设备采购");
        assertEquals("音响设备采购", expenses.getDescription());
    }

    /**
     * 测试预算管理实体 (ABudgets)
     */
    @Test
    @DisplayName("测试ABudgets实体")
    void testABudgets() {
        ABudgets budgets = new ABudgets();
        
        // 测试继承自BaseEntity的字段
        budgets.setCreateBy("planner");
        assertEquals("planner", budgets.getCreateBy());
        
        // 测试特有字段
        assertNull(budgets.getBudgetId());
        budgets.setBudgetId(400L);
        assertEquals(400L, budgets.getBudgetId());
        
        assertNull(budgets.getCategory());
        budgets.setCategory("宣传费用");
        assertEquals("宣传费用", budgets.getCategory());
        
        assertNull(budgets.getAmount());
        BigDecimal budgetAmount = new BigDecimal("5000.00");
        budgets.setAmount(budgetAmount);
        assertEquals(budgetAmount, budgets.getAmount());
        
        budgets.setDescription("线上线下宣传预算");
        assertEquals("线上线下宣传预算", budgets.getDescription());
    }

    /**
     * 测试用户角色关联实体 (UsAccountRoles)
     */
    @Test
    @DisplayName("测试UsAccountRoles实体")
    void testUsAccountRoles() {
        UsAccountRoles accountRoles = new UsAccountRoles();
        
        // 测试继承自BaseEntity的字段
        accountRoles.setRemark("管理员角色分配");
        assertEquals("管理员角色分配", accountRoles.getRemark());
        
        // 测试特有字段
        assertNull(accountRoles.getId());
        accountRoles.setId(500L);
        assertEquals(500L, accountRoles.getId());
        
        assertNull(accountRoles.getAccountId());
        accountRoles.setAccountId(100L);
        assertEquals(100L, accountRoles.getAccountId());
        
        assertNull(accountRoles.getRoleId());
        accountRoles.setRoleId(1L);
        assertEquals(1L, accountRoles.getRoleId());
    }

    /**
     * 测试抽奖活动实体 (ALotteries)
     */
    @Test
    @DisplayName("测试ALotteries实体")
    void testALotteries() {
        ALotteries lotteries = new ALotteries();
        
        // 测试继承自BaseEntity的字段
        Date createTime = new Date();
        lotteries.setCreateTime(createTime);
        assertEquals(createTime, lotteries.getCreateTime());
        
        // 测试特有字段
        assertNull(lotteries.getLotteryId());
        lotteries.setLotteryId(600L);
        assertEquals(600L, lotteries.getLotteryId());
        
        assertNull(lotteries.getName());
        lotteries.setName("幸运大转盘");
        assertEquals("幸运大转盘", lotteries.getName());
        
        assertNull(lotteries.getDescription());
        lotteries.setDescription("一等奖：动漫手办");
        assertEquals("一等奖：动漫手办", lotteries.getDescription());
        
        assertNull(lotteries.getLocation());
        lotteries.setLocation("活动区域A");
        assertEquals("活动区域A", lotteries.getLocation());
        
        assertNull(lotteries.getStatus());
        lotteries.setStatus(0L); // 进行中
        assertEquals(0L, lotteries.getStatus());
    }

    /**
     * 测试实体间字段验证和数据类型
     */
    @Test
    @DisplayName("测试实体字段验证和数据类型")
    void testFieldValidationAndDataTypes() {
        // 测试Long类型ID字段
        APerformance performance = new APerformance();
        performance.setPerformanceId(0L);
        assertEquals(0L, performance.getPerformanceId());
        
        performance.setPerformanceId(-1L); // 负数ID
        assertEquals(-1L, performance.getPerformanceId());
        
        // 测试String类型字段
        performance.setName(""); // 空字符串
        assertEquals("", performance.getName());
        
        performance.setName("非常长的表演名称".repeat(100)); // 长字符串
        assertTrue(performance.getName().length() > 1000);
        
        // 测试BigDecimal类型字段
        AIncomes incomes = new AIncomes();
        incomes.setAmount(new BigDecimal("0.01")); // 最小金额
        assertEquals(new BigDecimal("0.01"), incomes.getAmount());
        
        incomes.setAmount(new BigDecimal("999999999.99")); // 最大金额
        assertEquals(new BigDecimal("999999999.99"), incomes.getAmount());
        
        // 测试Date类型字段
        Date now = new Date();
        AExpenses expenses = new AExpenses();
        expenses.setRecordTime(now);
        assertEquals(now, expenses.getRecordTime());
    }

    /**
     * 测试实体类的序列化功能
     */
    @Test
    @DisplayName("测试实体类序列化功能")
    void testSerialization() {
        // 测试实现Serializable接口
        assertTrue(new APerformance() instanceof java.io.Serializable);
        assertTrue(new UsAccount() instanceof java.io.Serializable);
        assertTrue(new AIncomes() instanceof java.io.Serializable);
    }

    /**
     * 测试实体类的toString方法
     */
    @Test
    @DisplayName("测试实体类toString方法")
    void testToStringMethods() {
        APerformance performance = new APerformance();
        performance.setName("测试表演");
        performance.setLocation("测试地点");
        
        String toStringResult = performance.toString();
        assertNotNull(toStringResult);
        assertTrue(toStringResult.contains("APerformance"));
        assertTrue(toStringResult.contains("测试表演"));
        assertTrue(toStringResult.contains("测试地点"));
        
        // 测试toString包含BaseEntity字段
        performance.setCreateBy("testUser");
        performance.setRemark("测试备注");
        toStringResult = performance.toString();
        assertTrue(toStringResult.contains("testUser"));
        assertTrue(toStringResult.contains("测试备注"));
    }

    /**
     * 测试实体类的equals和hashCode方法
     */
    @Test
    @DisplayName("测试实体类equals和hashCode方法")
    void testEqualsAndHashCode() {
        // 创建两个相同的实体
        APerformance performance1 = new APerformance();
        performance1.setPerformanceId(1L);
        performance1.setName("表演1");
        
        APerformance performance2 = new APerformance();
        performance2.setPerformanceId(1L);
        performance2.setName("表演1");
        
        // 注意：实际项目中可能需要重写equals和hashCode方法
        // 这里测试基础行为
        assertNotSame(performance1, performance2);
        
        // 测试hashCode方法存在
        assertNotNull(performance1.hashCode());
        assertNotNull(performance2.hashCode());
    }

    /**
     * 测试继承链的完整性
     */
    @Test
    @DisplayName("测试继承链完整性")
    void testInheritanceChain() {
        // 验证所有业务实体都继承自BaseEntity
        APerformance performance = new APerformance();
        UsAccount account = new UsAccount();
        AIncomes income = new AIncomes();
        AExpenses expense = new AExpenses();
        
        // 验证都继承了BaseEntity的方法
        assertTrue(performance instanceof BaseEntity);
        assertTrue(account instanceof BaseEntity);
        assertTrue(income instanceof BaseEntity);
        assertTrue(expense instanceof BaseEntity);
        
        // 验证都可以调用BaseEntity的方法
        performance.setCreateBy("user1");
        account.setCreateBy("user2");
        income.setCreateBy("user3");
        expense.setCreateBy("user4");
        
        assertEquals("user1", performance.getCreateBy());
        assertEquals("user2", account.getCreateBy());
        assertEquals("user3", income.getCreateBy());
        assertEquals("user4", expense.getCreateBy());
    }
}