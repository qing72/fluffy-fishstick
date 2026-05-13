package com.school.score.dao;

import com.school.score.entity.Subject;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 科目数据访问接口
 */
@Mapper
public interface SubjectMapper {

    /**
     * 根据科目ID查询
     * @param subjectId 科目ID
     * @return 科目对象
     */
    Subject findBySubjectId(@Param("subjectId") Integer subjectId);

    /**
     * 查询所有科目
     * @return 科目列表
     */
    List<Subject> findAll();

    /**
     * 新增科目
     * @param subject 科目对象
     * @return 影响行数
     */
    int insert(Subject subject);

    /**
     * 更新科目
     * @param subject 科目对象
     * @return 影响行数
     */
    int update(Subject subject);

    /**
     * 删除科目
     * @param subjectId 科目ID
     * @return 影响行数
     */
    int deleteBySubjectId(@Param("subjectId") Integer subjectId);
}
