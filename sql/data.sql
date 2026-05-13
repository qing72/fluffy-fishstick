-- ============================================
-- 学生成绩管理系统 - 测试数据脚本
-- ============================================

USE student_score_management;

-- ============================================
-- 1. 用户测试数据
-- 密码统一为: 123456 (BCrypt加密)
-- ============================================
INSERT INTO `user` (`username`, `password`, `role`, `real_name`, `status`) VALUES
('admin',    '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'admin',    '系统管理员', 1),
('teacher1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'teacher',  '张老师',     1),
('teacher2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'teacher',  '李老师',     1),
('teacher3', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'teacher',  '王老师',     1),
('student1', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student',  '赵同学',     1),
('student2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student',  '钱同学',     1),
('student3', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student',  '孙同学',     1),
('student4', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student',  '李同学',     1),
('student5', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'student',  '周同学',     1);

-- ============================================
-- 2. 学生测试数据
-- ============================================
INSERT INTO `student` (`user_id`, `student_no`, `student_name`, `class_name`, `gender`, `enrollment_year`) VALUES
(5, '2023001', '赵同学', '计算机2301班', '男',   2023),
(6, '2023002', '钱同学', '计算机2301班', '女',   2023),
(7, '2023003', '孙同学', '计算机2301班', '男',   2023),
(8, '2023004', '李同学', '计算机2302班', '女',   2023),
(9, '2023005', '周同学', '计算机2302班', '男',   2023);

-- ============================================
-- 3. 科目测试数据
-- ============================================
INSERT INTO `subject` (`subject_name`, `subject_code`, `credit`, `semester`) VALUES
('高等数学',   'MATH001', 4.0, '2023-2024-1'),
('大学英语',   'ENG001',  3.0, '2023-2024-1'),
('数据结构',   'CS001',   3.5, '2023-2024-2'),
('操作系统',   'CS002',   3.0, '2023-2024-2'),
('软件工程',   'CS003',   3.0, '2023-2024-2');

-- ============================================
-- 4. 成绩测试数据
-- ============================================
INSERT INTO `score` (`student_id`, `subject_id`, `score`, `teacher_id`, `remark`) VALUES
-- 高等数学成绩
(1, 1, 85.0, 2, NULL),
(2, 1, 92.0, 2, NULL),
(3, 1, 78.0, 2, NULL),
(4, 1, 65.0, 2, NULL),
(5, 1, 88.0, 2, NULL),
-- 大学英语成绩
(1, 2, 76.0, 2, NULL),
(2, 2, 88.0, 2, NULL),
(3, 2, 95.0, 2, NULL),
(4, 2, 72.0, 2, NULL),
(5, 2, 81.0, 2, NULL),
-- 数据结构成绩
(1, 3, 90.0, 3, NULL),
(2, 3, 82.0, 3, NULL),
(3, 3, 68.0, 3, NULL),
(4, 3, 75.0, 3, NULL),
(5, 3, 93.0, 3, NULL),
-- 操作系统成绩
(1, 4, 72.0, 3, NULL),
(2, 4, 86.0, 3, NULL),
(3, 4, 91.0, 3, NULL),
(4, 4, 60.0, 3, NULL),
(5, 4, 79.0, 3, NULL),
-- 软件工程成绩
(1, 5, 95.0, 4, NULL),
(2, 5, 87.0, 4, NULL),
(3, 5, 73.0, 4, NULL),
(4, 5, 82.0, 4, NULL),
(5, 5, 90.0, 4, NULL);
