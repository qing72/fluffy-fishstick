package com.school.score.service;

import com.school.score.entity.Student;
import com.school.score.entity.Subject;

import java.util.List;

/**
 * 管理员服务接口
 */
public interface AdminService {

    // ========== 学生管理 ==========

    /**
     * 查询所有学生
     * @return 学生列表
     */
    List<Student> getAllStudents();

    /**
     * 根据班级查询学生
     * @param className 班级名称
     * @return 学生列表
     */
    List<Student> getStudentsByClass(String className);

    /**
     * 新增学生
     * @param student 学生对象
     * @return 是否成功
     */
    boolean addStudent(Student student);

    /**
     * 更新学生信息
     * @param student 学生对象
     * @return 是否成功
     */
    boolean updateStudent(Student student);

    /**
     * 删除学生
     * @param studentId 学生ID
     * @return 是否成功
     */
    boolean deleteStudent(Integer studentId);

    // ========== 科目管理 ==========

    /**
     * 查询所有科目
     * @return 科目列表
     */
    List<Subject> getAllSubjects();

    /**
     * 新增科目
     * @param subject 科目对象
     * @return 是否成功
     */
    boolean addSubject(Subject subject);

    /**
     * 更新科目
     * @param subject 科目对象
     * @return 是否成功
     */
    boolean updateSubject(Subject subject);

    /**
     * 删除科目
     * @param subjectId 科目ID
     * @return 是否成功
     */
    boolean deleteSubject(Integer subjectId);
}
