package com.school.score.controller;

import com.school.score.common.Result;
import com.school.score.entity.User;
import com.school.score.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户控制器
 * 处理用户登录、注册、信息修改等请求
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录
     * @param params 包含username和password
     * @param session HTTP会话
     * @return 登录结果
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> params, HttpSession session) {
        String username = params.get("username");
        String password = params.get("password");

        // 1. 参数校验
        if (username == null || username.trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (password == null || password.trim().isEmpty()) {
            return Result.error("密码不能为空");
        }

        // 2. 调用服务层进行登录验证
        User user;
        try {
            user = userService.login(username, password);
        } catch (IllegalArgumentException e) {
            return Result.error(403, e.getMessage()); // 账号被禁用
        }
        if (user == null) {
            return Result.error(401, "用户名或密码错误");
        }

        // 3. 保存用户信息到Session
        session.setAttribute("currentUser", user);

        // 4. 返回用户信息
        Map<String, Object> data = new HashMap<>();
        data.put("userId", user.getUserId());
        data.put("username", user.getUsername());
        data.put("role", user.getRole());
        data.put("realName", user.getRealName());

        return Result.success("登录成功", data);
    }

    /**
     * 用户登出
     * @param session HTTP会话
     * @return 登出结果
     */
    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("currentUser");
        return Result.success("登出成功");
    }

    /**
     * 获取当前登录用户信息
     * @param session HTTP会话
     * @return 用户信息
     */
    @GetMapping("/current")
    public Result<User> getCurrentUser(HttpSession session) {
        User user = (User) session.getAttribute("currentUser");
        if (user == null) {
            return Result.error(401, "未登录");
        }
        return Result.success(user);
    }

    /**
     * 修改密码
     * @param params 包含userId, oldPassword, newPassword
     * @return 修改结果
     */
    @PutMapping("/password")
    public Result<Void> changePassword(@RequestBody Map<String, Object> params) {
        Integer userId = (Integer) params.get("userId");
        String newPassword = (String) params.get("newPassword");

        User user = new User();
        user.setUserId(userId);
        user.setPassword(newPassword);

        boolean success = userService.updateUser(user);
        return success ? Result.success("密码修改成功") : Result.error("密码修改失败");
    }
}
