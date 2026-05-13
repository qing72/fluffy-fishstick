package com.school.score.service;

import com.school.score.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 用户服务测试类
 */
@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void testLoginSuccess() {
        // 测试正常登录（需要数据库中有测试数据）
        // User user = userService.login("admin", "123456");
        // assertNotNull(user, "登录应该成功");
        // assertEquals("admin", user.getRole(), "角色应为admin");
    }

    @Test
    void testLoginWithWrongPassword() {
        // 测试错误密码登录
        User user = userService.login("admin", "wrongpassword");
        assertNull(user, "错误密码登录应返回null");
    }

    @Test
    void testLoginWithNonexistentUser() {
        // 测试不存在的用户登录
        User user = userService.login("nonexistent", "123456");
        assertNull(user, "不存在的用户登录应返回null");
    }

    @Test
    void testAddUser() {
        // 测试添加用户
        User user = new User();
        user.setUsername("test_user_" + System.currentTimeMillis());
        user.setPassword("123456");
        user.setRole("student");
        user.setRealName("测试用户");

        boolean result = userService.addUser(user);
        assertTrue(result, "添加用户应成功");
    }

    @Test
    void testAddDuplicateUser() {
        // 测试添加重复用户名的用户
        User user = new User();
        user.setUsername("admin"); // 已存在的用户名
        user.setPassword("123456");
        user.setRole("admin");

        boolean result = userService.addUser(user);
        assertFalse(result, "添加重复用户名应失败");
    }
}
