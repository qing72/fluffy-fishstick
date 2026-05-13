package com.school.score.dao;

import com.school.score.entity.Score;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 成绩数据访问接口
 */
@Mapper
public interface ScoreMapper {

    /**
     * 根据成绩ID查询
     * @param scoreId 成绩ID
     * @return 成绩对象（含关联信息）
     */
    Score findByScoreId(@Param("scoreId") Integer scoreId);

    /**
     * 根据学生ID查询成绩列表
     * @param studentId 学生ID
     * @return 成绩列表
     */
    List<Score> findByStudentId(@Param("studentId") Integer studentId);

    /**
     * 根据科目ID查询成绩列表
     * @param subjectId 科目ID
     * @return 成绩列表
     */
    List<Score> findBySubjectId(@Param("subjectId") Integer subjectId);

    /**
     * 根据班级和科目查询成绩列表
     * @param params 查询参数（className, subjectId）
     * @return 成绩列表
     */
    List<Score> findByClassAndSubject(Map<String, Object> params);

    /**
     * 查询所有成绩
     * @return 成绩列表
     */
    List<Score> findAll();

    /**
     * 新增成绩
     * @param score 成绩对象
     * @return 影响行数
     */
    int insert(Score score);

    /**
     * 更新成绩
     * @param score 成绩对象
     * @return 影响行数
     */
    int update(Score score);

    /**
     * 删除成绩
     * @param scoreId 成绩ID
     * @return 影响行数
     */
    int deleteByScoreId(@Param("scoreId") Integer scoreId);

    /**
     * 查询班级科目统计信息（平均分、最高分、最低分）
     * @param params 查询参数（className, subjectId）
     * @return 统计结果
     */
    Map<String, Object> getStatistics(Map<String, Object> params);
}
