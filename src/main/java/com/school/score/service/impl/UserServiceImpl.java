package com.school.score.service.impl;

import com.school.score.dao.UserMapper;
import com.school.score.entity.User;
import com.school.score.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public User login(String username, String password) {
        // 1. 根据用户名查询用户
        User user = userMapper.findByUsername(username);
        if (user == null) {
            return null;
        }
        // 2. 先检查账号状态（在密码验证之前，区分禁用账号和密码错误）
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new IllegalArgumentException("账号已被禁用");
        }
        // 3. 验证密码
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return null;
        }
        // 4. 登录成功，清除密码后返回
        user.setPassword(null);
        return user;
    }

    @Override
    public User getUserById(Integer userId) {
        User user = userMapper.findByUserId(userId);
        if (user != null) {
            user.setPassword(null);
        }
        return user;
    }

    @Override
    public boolean addUser(User user) {
        // 1. 检查用户名是否已存在
        User existing = userMapper.findByUsername(user.getUsername());
        if (existing != null) {
            return false;
        }
        // 2. 加密密码
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // 3. 设置默认状态
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        // 4. 插入数据库
        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean updateUser(User user) {
        // 如果修改了密码，需要加密
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        } else {
            user.setPassword(null); // 不修改密码时设为null，避免覆盖
        }
        return userMapper.update(user) > 0;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userMapper.findAll();
        // 清除密码信息
        users.forEach(u -> u.setPassword(null));
        return users;
    }

    @Override
    public boolean deleteUser(Integer userId) {
        return userMapper.deleteByUserId(userId) > 0;
    }
}
