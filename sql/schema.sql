-- ============================================
-- 学生成绩管理系统 - 数据库建表脚本
-- 数据库名称：student_score_management
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS student_score_management
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_general_ci;

USE student_score_management;

-- ============================================
-- 1. 用户表（user）
-- 存储所有用户的基本信息和认证信息
-- ============================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `user_id`      INT           NOT NULL AUTO_INCREMENT COMMENT '用户ID，主键自增',
    `username`     VARCHAR(50)   NOT NULL                COMMENT '用户名，唯一，非空',
    `password`     VARCHAR(100)  NOT NULL                COMMENT '密码（加密存储），非空',
    `role`         VARCHAR(20)   NOT NULL                COMMENT '角色：teacher/student/admin',
    `real_name`    VARCHAR(50)   DEFAULT NULL            COMMENT '真实姓名',
    `create_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `status`       INT           DEFAULT 1               COMMENT '状态：0-禁用，1-启用',
    PRIMARY KEY (`user_id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ============================================
-- 2. 学生表（student）
-- 存储学生的详细信息
-- ============================================
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
    `student_id`      INT           NOT NULL AUTO_INCREMENT COMMENT '学生ID，主键自增',
    `user_id`         INT           NOT NULL                COMMENT '关联用户ID',
    `student_no`      VARCHAR(20)   NOT NULL                COMMENT '学号，唯一，非空',
    `student_name`    VARCHAR(50)   NOT NULL                COMMENT '学生姓名',
    `class_name`      VARCHAR(50)   DEFAULT NULL            COMMENT '班级',
    `gender`          VARCHAR(10)   DEFAULT NULL            COMMENT '性别',
    `enrollment_year` INT           DEFAULT NULL            COMMENT '入学年份',
    `create_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`student_id`),
    UNIQUE KEY `uk_student_no` (`student_no`),
    KEY `fk_student_user` (`user_id`),
    CONSTRAINT `fk_student_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- ============================================
-- 3. 科目表（subject）
-- 存储课程科目的基本信息
-- ============================================
DROP TABLE IF EXISTS `subject`;
CREATE TABLE `subject` (
    `subject_id`   INT           NOT NULL AUTO_INCREMENT COMMENT '科目ID，主键自增',
    `subject_name` VARCHAR(100)  NOT NULL                COMMENT '科目名称，非空',
    `subject_code` VARCHAR(20)   NOT NULL                COMMENT '科目编码，唯一',
    `credit`       DOUBLE        DEFAULT NULL            COMMENT '学分',
    `semester`     VARCHAR(20)   DEFAULT NULL            COMMENT '学期',
    `create_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`  DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`subject_id`),
    UNIQUE KEY `uk_subject_code` (`subject_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科目表';

-- ============================================
-- 4. 成绩表（score）
-- 存储学生的成绩信息
-- ============================================
DROP TABLE IF EXISTS `score`;
CREATE TABLE `score` (
    `score_id`    INT           NOT NULL AUTO_INCREMENT COMMENT '成绩ID，主键自增',
    `student_id`  INT           NOT NULL                COMMENT '学生ID，外键',
    `subject_id`  INT           NOT NULL                COMMENT '科目ID，外键',
    `score`       DOUBLE        NOT NULL                COMMENT '成绩（0-100）',
    `teacher_id`  INT           NOT NULL                COMMENT '录入教师ID',
    `create_time` DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '录入时间',
    `update_time` DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `remark`      VARCHAR(200)  DEFAULT NULL            COMMENT '备注',
    PRIMARY KEY (`score_id`),
    UNIQUE KEY `uk_student_subject` (`student_id`, `subject_id`),
    KEY `fk_score_student` (`student_id`),
    KEY `fk_score_subject` (`subject_id`),
    KEY `fk_score_teacher` (`teacher_id`),
    CONSTRAINT `fk_score_student` FOREIGN KEY (`student_id`) REFERENCES `student` (`student_id`) ON DELETE CASCADE,
    CONSTRAINT `fk_score_subject` FOREIGN KEY (`subject_id`) REFERENCES `subject` (`subject_id`) ON DELETE CASCADE,
    CONSTRAINT `fk_score_teacher` FOREIGN KEY (`teacher_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE,
    CONSTRAINT `chk_score_range` CHECK (`score` >= 0 AND `score` <= 100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成绩表';
