package com.school.score.service.impl;

import com.school.score.dao.StudentMapper;
import com.school.score.dao.SubjectMapper;
import com.school.score.dao.UserMapper;
import com.school.score.entity.Student;
import com.school.score.entity.Subject;
import com.school.score.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 管理员服务实现类
 */
@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private SubjectMapper subjectMapper;

    @Autowired
    private UserMapper userMapper;

    // ========== 学生管理 ==========

    @Override
    public List<Student> getAllStudents() {
        return studentMapper.findAll();
    }

    @Override
    public List<Student> getStudentsByClass(String className) {
        return studentMapper.findByClassName(className);
    }

    @Override
    @Transactional
    public boolean addStudent(Student student) {
        // 1. 验证学号唯一性
        Student existing = studentMapper.findByStudentNo(student.getStudentNo());
        if (existing != null) {
            throw new IllegalArgumentException("学号已存在");
        }
        // 2. 插入学生记录
        return studentMapper.insert(student) > 0;
    }

    @Override
    public boolean updateStudent(Student student) {
        return studentMapper.update(student) > 0;
    }

    @Override
    @Transactional
    public boolean deleteStudent(Integer studentId) {
        return studentMapper.deleteByStudentId(studentId) > 0;
    }

    // ========== 科目管理 ==========

    @Override
    public List<Subject> getAllSubjects() {
        return subjectMapper.findAll();
    }

    @Override
    public boolean addSubject(Subject subject) {
        return subjectMapper.insert(subject) > 0;
    }

    @Override
    public boolean updateSubject(Subject subject) {
        return subjectMapper.update(subject) > 0;
    }

    @Override
    public boolean deleteSubject(Integer subjectId) {
        return subjectMapper.deleteBySubjectId(subjectId) > 0;
    }
}
