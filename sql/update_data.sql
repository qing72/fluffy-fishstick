-- 更新科目名称，添加更具体的描述
USE student_score_management;

-- 更新科目名称
UPDATE subject SET subject_name='高等数学A', credit=4.0, semester='2023-2024-1' WHERE subject_id=1;
UPDATE subject SET subject_name='大学英语(二)', credit=3.0, semester='2023-2024-1' WHERE subject_id=2;
UPDATE subject SET subject_name='数据结构与算法', credit=3.5, semester='2023-2024-2' WHERE subject_id=3;
UPDATE subject SET subject_name='操作系统原理', credit=3.0, semester='2023-2024-2' WHERE subject_id=4;
UPDATE subject SET subject_name='软件工程导论', credit=3.0, semester='2023-2024-2' WHERE subject_id=5;

-- 更新班级名称，更具体
UPDATE student SET class_name='计算机科学与技术2301班' WHERE class_name='计算机2301班';
UPDATE student SET class_name='计算机科学与技术2302班' WHERE class_name='计算机2302班';

-- 添加更多科目
INSERT INTO subject (subject_name, subject_code, credit, semester) VALUES
('线性代数', 'MATH002', 3.0, '2023-2024-1'),
('大学物理', 'PHY001', 4.0, '2023-2024-2'),
('计算机网络', 'CS004', 3.0, '2023-2024-2'),
('数据库系统概论', 'CS005', 3.5, '2023-2024-2');

-- 为现有学生添加更多成绩（新增科目的成绩）
INSERT INTO score (student_id, subject_id, score, teacher_id, remark) VALUES
-- 线性代数 (subject_id=6)
(1, 6, 82.0, 2, '期中成绩较好'),
(2, 6, 91.0, 2, NULL),
(3, 6, 74.0, 2, NULL),
(4, 6, 68.0, 2, '需加强练习'),
(5, 6, 86.0, 2, NULL),
-- 大学物理 (subject_id=7)
(1, 7, 79.0, 4, NULL),
(2, 7, 85.0, 4, NULL),
(3, 7, 92.0, 4, '表现优秀'),
(4, 7, 63.0, 4, NULL),
(5, 7, 77.0, 4, NULL),
-- 计算机网络 (subject_id=8)
(1, 8, 88.0, 3, NULL),
(2, 8, 76.0, 3, NULL),
(3, 8, 83.0, 3, NULL),
(4, 8, 71.0, 3, '实验部分需加强'),
(5, 8, 94.0, 3, '课堂表现积极'),
-- 数据库系统概论 (subject_id=9)
(1, 9, 91.0, 3, '实验报告优秀'),
(2, 9, 84.0, 3, NULL),
(3, 9, 79.0, 3, NULL),
(4, 9, 66.0, 3, NULL),
(5, 9, 87.0, 3, NULL);
