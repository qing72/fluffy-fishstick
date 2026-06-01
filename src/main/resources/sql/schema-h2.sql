-- ============================================
-- 学生成绩管理系统 - H2数据库建表脚本
-- 兼容H2内嵌数据库语法
-- ============================================

-- 1. 用户表
DROP TABLE IF EXISTS score;
DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS subject;
DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
    user_id      INT           NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username     VARCHAR(50)   NOT NULL                COMMENT '用户名',
    password     VARCHAR(100)  NOT NULL                COMMENT '密码',
    role         VARCHAR(20)   NOT NULL                COMMENT '角色',
    real_name    VARCHAR(50)   DEFAULT NULL            COMMENT '真实姓名',
    create_time  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    status       INT           DEFAULT 1               COMMENT '状态',
    PRIMARY KEY (user_id),
    CONSTRAINT uk_username UNIQUE (username)
);

-- 2. 学生表
CREATE TABLE student (
    student_id      INT           NOT NULL AUTO_INCREMENT COMMENT '学生ID',
    user_id         INT           NOT NULL                COMMENT '关联用户ID',
    student_no      VARCHAR(20)   NOT NULL                COMMENT '学号',
    student_name    VARCHAR(50)   NOT NULL                COMMENT '学生姓名',
    class_name      VARCHAR(50)   DEFAULT NULL            COMMENT '班级',
    gender          VARCHAR(10)   DEFAULT NULL            COMMENT '性别',
    enrollment_year INT           DEFAULT NULL            COMMENT '入学年份',
    create_time     TIMESTAMP     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time     TIMESTAMP     DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (student_id),
    CONSTRAINT uk_student_no UNIQUE (student_no),
    CONSTRAINT fk_student_user FOREIGN KEY (user_id) REFERENCES `user` (user_id) ON DELETE CASCADE
);

-- 3. 科目表
CREATE TABLE subject (
    subject_id   INT           NOT NULL AUTO_INCREMENT COMMENT '科目ID',
    subject_name VARCHAR(100)  NOT NULL                COMMENT '科目名称',
    subject_code VARCHAR(20)   NOT NULL                COMMENT '科目编码',
    credit       DOUBLE        DEFAULT NULL            COMMENT '学分',
    semester     VARCHAR(20)   DEFAULT NULL            COMMENT '学期',
    create_time  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (subject_id),
    CONSTRAINT uk_subject_code UNIQUE (subject_code)
);

-- 4. 成绩表
CREATE TABLE score (
    score_id    INT           NOT NULL AUTO_INCREMENT COMMENT '成绩ID',
    student_id  INT           NOT NULL                COMMENT '学生ID',
    subject_id  INT           NOT NULL                COMMENT '科目ID',
    score       DOUBLE        NOT NULL                COMMENT '成绩',
    teacher_id  INT           NOT NULL                COMMENT '录入教师ID',
    create_time TIMESTAMP     DEFAULT CURRENT_TIMESTAMP COMMENT '录入时间',
    update_time TIMESTAMP     DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    remark      VARCHAR(200)  DEFAULT NULL            COMMENT '备注',
    PRIMARY KEY (score_id),
    CONSTRAINT uk_student_subject UNIQUE (student_id, subject_id),
    CONSTRAINT fk_score_student FOREIGN KEY (student_id) REFERENCES student (student_id) ON DELETE CASCADE,
    CONSTRAINT fk_score_subject FOREIGN KEY (subject_id) REFERENCES subject (subject_id) ON DELETE CASCADE,
    CONSTRAINT fk_score_teacher FOREIGN KEY (teacher_id) REFERENCES `user` (user_id) ON DELETE CASCADE
    CONSTRAINT chk_score_range CHECK (score >= 0 AND score <= 100)
);
