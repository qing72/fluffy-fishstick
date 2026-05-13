package com.school.score.dao;

import com.school.score.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 学生数据访问接口
 */
@Mapper
public interface StudentMapper {

    /**
     * 根据学生ID查询
     * @param studentId 学生ID
     * @return 学生对象
     */
    Student findByStudentId(@Param("studentId") Integer studentId);

    /**
     * 根据用户ID查询学生
     * @param userId 用户ID
     * @return 学生对象
     */
    Student findByUserId(@Param("userId") Integer userId);

    /**
     * 根据学号查询学生
     * @param studentNo 学号
     * @return 学生对象
     */
    Student findByStudentNo(@Param("studentNo") String studentNo);

    /**
     * 查询所有学生
     * @return 学生列表
     */
    List<Student> findAll();

    /**
     * 根据班级查询学生
     * @param className 班级名称
     * @return 学生列表
     */
    List<Student> findByClassName(@Param("className") String className);

    /**
     * 新增学生
     * @param student 学生对象
     * @return 影响行数
     */
    int insert(Student student);

    /**
     * 更新学生信息
     * @param student 学生对象
     * @return 影响行数
     */
    int update(Student student);

    /**
     * 删除学生
     * @param studentId 学生ID
     * @return 影响行数
     */
    int deleteByStudentId(@Param("studentId") Integer studentId);
}
