package com.school.score.service;

import com.school.score.entity.User;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @return 登录成功返回用户对象，失败返回null
     * @throws IllegalArgumentException 账号被禁用时抛出异常
     */
    User login(String username, String password) throws IllegalArgumentException;

    /**
     * 根据用户ID查询用户
     * @param userId 用户ID
     * @return 用户对象
     */
    User getUserById(Integer userId);

    /**
     * 新增用户
     * @param user 用户对象
     * @return 是否成功
     */
    boolean addUser(User user);

    /**
     * 更新用户信息
     * @param user 用户对象
     * @return 是否成功
     */
    boolean updateUser(User user);

    /**
     * 查询所有用户
     * @return 用户列表
     */
    List<User> getAllUsers();

    /**
     * 删除用户
     * @param userId 用户ID
     * @return 是否成功
     */
    boolean deleteUser(Integer userId);
}
