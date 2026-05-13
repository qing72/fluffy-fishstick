package com.school.score.entity;

import lombok.Data;
import java.util.Date;

/**
 * 用户实体类
 * 对应数据库表：user
 */
@Data
public class User {

    /** 用户ID（主键，自增） */
    private Integer userId;

    /** 用户名（唯一，非空） */
    private String username;

    /** 密码（加密存储，非空） */
    private String password;

    /** 角色（teacher/student/admin，非空） */
    private String role;

    /** 真实姓名 */
    private String realName;

    /** 创建时间 */
    private Date createTime;

    /** 更新时间 */
    private Date updateTime;

    /** 状态（0-禁用，1-启用） */
    private Integer status;
}
