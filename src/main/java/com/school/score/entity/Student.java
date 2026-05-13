package com.school.score.entity;

import lombok.Data;
import java.util.Date;

/**
 * 学生实体类
 * 对应数据库表：student
 */
@Data
public class Student {

    /** 学生ID（主键，自增） */
    private Integer studentId;

    /** 关联用户ID */
    private Integer userId;

    /** 学号（唯一，非空） */
    private String studentNo;

    /** 学生姓名 */
    private String studentName;

    /** 班级 */
    private String className;

    /** 性别 */
    private String gender;

    /** 入学年份 */
    private Integer enrollmentYear;

    /** 创建时间 */
    private Date createTime;

    /** 更新时间 */
    private Date updateTime;
}
