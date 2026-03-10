package com.managementor.common.core.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import com.managementor.common.constant.HttpStatus;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.beans.PropertyEditorSupport;
import java.util.Date;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * BaseController 继承体系测试用例
 * 
 * @author managementor
 */
@DisplayName("BaseController 继承体系测试")
class BaseControllerTest {

    private TestBaseController testController;
    private MockHttpServletRequest request;
    private HttpSession session;

    @BeforeEach
    void setUp() {
        testController = new TestBaseController();
        request = new MockHttpServletRequest();
        session = new MockHttpSession();
        request.setSession(session);
        
        // 设置RequestContextHolder以便Spring Web相关功能正常工作
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
    }

    /**
     * 测试initBinder日期转换功能
     */
    @Test
    @DisplayName("测试initBinder日期转换功能")
    void testInitBinder() {
        WebDataBinder binder = spy(new WebDataBinder(null));
        
        testController.initBinder(binder);
        
        // 验证日期编辑器是否注册
        verify(binder).registerCustomEditor(eq(Date.class), any());
        
        // 测试日期转换
        PropertyEditorSupport editor = getDateEditor(binder);
        assertNotNull(editor);
        
        // 测试有效的日期字符串
        editor.setAsText("2025-01-01");
        Object value = editor.getValue();
        assertNotNull(value);
        assertTrue(value instanceof Date);
        
        // 测试空字符串
        editor.setAsText("");
        assertNull(editor.getValue());
    }

    /**
     * 测试startPage方法
     */
    @Test
    @DisplayName("测试startPage方法")
    void testStartPage() {
        // 设置分页参数
        request.setParameter("pageNum", "2");
        request.setParameter("pageSize", "20");
        
        assertDoesNotThrow(() -> testController.startPage());
        
        // 注意：实际测试需要检查PageUtils的状态
        // 这里只是验证方法不抛出异常
    }

    /**
     * 测试startOrderBy方法
     */
    @Test
    @DisplayName("测试startOrderBy方法")
    void testStartOrderBy() {
        // 设置排序参数
        request.setParameter("orderBy", "create_time desc");
        
        assertDoesNotThrow(() -> testController.startOrderBy());
        
        // 测试包含特殊字符的排序（应该被转义）
        request.setParameter("orderBy", "create_time'; DROP TABLE users; --");
        assertDoesNotThrow(() -> testController.startOrderBy());
    }

    /**
     * 测试clearPage方法
     */
    @Test
    @DisplayName("测试clearPage方法")
    void testClearPage() {
        // 清理分页
        assertDoesNotThrow(() -> testController.clearPage());
    }

    /**
     * 测试getDataTable方法
     */
    @Test
    @DisplayName("测试getDataTable方法")
    void testGetDataTable() {
        // 测试空列表
        var emptyResult = testController.getDataTable(Arrays.asList());
        assertEquals(HttpStatus.SUCCESS, emptyResult.getCode());
        assertEquals("查询成功", emptyResult.getMsg());
        assertEquals(0, emptyResult.getTotal());
        assertTrue(emptyResult.getRows().isEmpty());

        // 测试非空列表
        List<String> testData = Arrays.asList("item1", "item2", "item3");
        var result = testController.getDataTable(testData);
        
        assertEquals(HttpStatus.SUCCESS, result.getCode());
        assertEquals("查询成功", result.getMsg());
        assertEquals(3, result.getRows().size());
        assertEquals(3, result.getTotal());
        assertEquals("item1", result.getRows().get(0));
    }

    /**
     * 测试成功响应方法
     */
    @Test
    @DisplayName("测试成功响应方法")
    void testSuccessMethods() {
        // 测试无参数success
        var result1 = testController.success();
        assertEquals(HttpStatus.SUCCESS, result1.getCode());
        assertEquals("操作成功", result1.getMsg());

        // 测试带消息的success
        var result2 = testController.success("自定义成功消息");
        assertEquals(HttpStatus.SUCCESS, result2.getCode());
        assertEquals("自定义成功消息", result2.getMsg());

        // 测试带数据的success
        var testData = new Object();
        var result3 = testController.success(testData);
        assertEquals(HttpStatus.SUCCESS, result3.getCode());
        assertEquals("操作成功", result3.getMsg());
        assertEquals(testData, result3.getData());
    }

    /**
     * 测试失败响应方法
     */
    @Test
    @DisplayName("测试失败响应方法")
    void testErrorMethods() {
        // 测试无参数error
        var result1 = testController.error();
        assertEquals(HttpStatus.ERROR, result1.getCode());
        assertEquals("操作失败", result1.getMsg());

        // 测试带消息的error
        var result2 = testController.error("自定义错误消息");
        assertEquals(HttpStatus.ERROR, result2.getCode());
        assertEquals("自定义错误消息", result2.getMsg());
    }

    /**
     * 测试警告响应方法
     */
    @Test
    @DisplayName("测试警告响应方法")
    void testWarnMethod() {
        var result = testController.warn("警告消息");
        assertEquals(HttpStatus.WARN, result.getCode());
        assertEquals("警告消息", result.getMsg());
    }

    /**
     * 测试toAjax方法 - int参数版本
     */
    @Test
    @DisplayName("测试toAjax方法-int参数版本")
    void testToAjaxInt() {
        // 测试成功情况（rows > 0）
        var result1 = testController.toAjax(1);
        assertEquals(HttpStatus.SUCCESS, result1.getCode());
        assertEquals("操作成功", result1.getMsg());

        // 测试失败情况（rows = 0）
        var result2 = testController.toAjax(0);
        assertEquals(HttpStatus.ERROR, result2.getCode());
        assertEquals("操作失败", result2.getMsg());

        // 测试失败情况（rows < 0）
        var result3 = testController.toAjax(-1);
        assertEquals(HttpStatus.ERROR, result3.getCode());
        assertEquals("操作失败", result3.getMsg());

        // 测试大数值
        var result4 = testController.toAjax(1000);
        assertEquals(HttpStatus.SUCCESS, result4.getCode());
    }

    /**
     * 测试toAjax方法 - boolean参数版本
     */
    @Test
    @DisplayName("测试toAjax方法-boolean参数版本")
    void testToAjaxBoolean() {
        // 测试true情况
        var result1 = testController.toAjax(true);
        assertEquals(HttpStatus.SUCCESS, result1.getCode());
        assertEquals("操作成功", result1.getMsg());

        // 测试false情况
        var result2 = testController.toAjax(false);
        assertEquals(HttpStatus.ERROR, result2.getCode());
        assertEquals("操作失败", result2.getMsg());
    }

    /**
     * 测试redirect方法
     */
    @Test
    @DisplayName("测试redirect方法")
    void testRedirect() {
        // 测试基本URL
        String result1 = testController.redirect("/test");
        assertEquals("redirect:/test", result1);

        // 测试带参数的URL
        String result2 = testController.redirect("/test?param=value");
        assertEquals("redirect:/test?param=value", result2);

        // 测试空字符串
        String result3 = testController.redirect("");
        assertEquals("redirect:", result3);

        // 测试null值
        String result4 = testController.redirect(null);
        assertEquals("redirect:null", result4);
    }

    /**
     * 测试getLoginUser方法
     */
    @Test
    @DisplayName("测试getLoginUser方法")
    void testGetLoginUser() {
        // 在实际应用中需要设置SecurityContext
        // 这里测试方法存在且可以调用
        assertDoesNotThrow(() -> testController.getLoginUser());
    }

    /**
     * 测试getUserId方法
     */
    @Test
    @DisplayName("测试getUserId方法")
    void testGetUserId() {
        // 测试方法存在且可以调用
        assertDoesNotThrow(() -> testController.getUserId());
    }

    /**
     * 测试getDeptId方法
     */
    @Test
    @DisplayName("测试getDeptId方法")
    void testGetDeptId() {
        // 测试方法存在且可以调用
        assertDoesNotThrow(() -> testController.getDeptId());
    }

    /**
     * 测试getUsername方法
     */
    @Test
    @DisplayName("测试getUsername方法")
    void testGetUsername() {
        // 测试方法存在且可以调用
        assertDoesNotThrow(() -> testController.getUsername());
    }

    /**
     * 测试继承链中的方法调用
     */
    @Test
    @DisplayName("测试继承链中的方法调用")
    void testInheritanceMethodCalls() {
        // 模拟具体的Controller子类
        TestControllerSubClass controller = new TestControllerSubClass();
        
        // 测试可以调用父类方法
        var result = controller.success("测试继承");
        assertEquals(HttpStatus.SUCCESS, result.getCode());
        assertEquals("测试继承", result.getMsg());

        // 测试分页功能
        controller.startPage();
        var dataResult = controller.getDataTable(Arrays.asList("test1", "test2"));
        assertEquals(2, dataResult.getTotal());
    }

    /**
     * 测试异常处理情况
     */
    @Test
    @DisplayName("测试异常处理情况")
    void testExceptionHandling() {
        // 测试无效日期格式的处理
        WebDataBinder binder = new WebDataBinder(null);
        testController.initBinder(binder);
        
        PropertyEditorSupport editor = getDateEditor(binder);
        assertNotNull(editor);
        
        // 测试无效日期字符串（应该不会抛出异常，而是返回null）
        assertDoesNotThrow(() -> editor.setAsText("invalid-date"));
        assertNull(editor.getValue());
    }

    /**
     * 测试Logger功能
     */
    @Test
    @DisplayName("测试Logger功能")
    void testLogger() {
        assertNotNull(testController.logger);
        assertTrue(testController.logger instanceof org.slf4j.Logger);
        
        // 测试logger名称
        String loggerName = testController.logger.getName();
        assertTrue(loggerName.contains("TestBaseController"));
    }

    /**
     * 辅助方法：获取注册的日期编辑器
     */
    private PropertyEditorSupport getDateEditor(WebDataBinder binder) {
        // 通过反射或测试框架获取注册的编辑器
        // 这里简化处理，实际可能需要更复杂的获取方式
        try {
            var field = binder.getClass().getDeclaredField("editors");
            field.setAccessible(true);
            var editors = (java.util.Map<?, ?>) field.get(binder);
            return (PropertyEditorSupport) editors.get(Date.class);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 测试用的BaseController子类
     */
    static class TestBaseController extends BaseController {
        // 用于测试继承的父类方法
    }

    /**
     * 测试用的Controller子类
     */
    static class TestControllerSubClass extends BaseController {
        // 模拟具体的Controller实现
    }
}