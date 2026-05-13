package com.school.score.service;

import com.school.score.entity.Score;

import java.util.List;
import java.util.Map;

/**
 * 成绩服务接口
 */
public interface ScoreService {

    /**
     * 录入成绩
     * @param score 成绩对象
     * @return 是否成功
     */
    boolean addScore(Score score);

    /**
     * 修改成绩
     * @param score 成绩对象
     * @return 是否成功
     */
    boolean updateScore(Score score);

    /**
     * 删除成绩
     * @param scoreId 成绩ID
     * @return 是否成功
     */
    boolean deleteScore(Integer scoreId);

    /**
     * 根据成绩ID查询
     * @param scoreId 成绩ID
     * @return 成绩对象
     */
    Score getScoreById(Integer scoreId);

    /**
     * 根据学生ID查询成绩列表
     * @param studentId 学生ID
     * @return 成绩列表
     */
    List<Score> getScoresByStudentId(Integer studentId);

    /**
     * 根据科目ID查询成绩列表
     * @param subjectId 科目ID
     * @return 成绩列表
     */
    List<Score> getScoresBySubjectId(Integer subjectId);

    /**
     * 根据班级和科目查询成绩
     * @param className 班级名称
     * @param subjectId 科目ID
     * @return 成绩列表
     */
    List<Score> getScoresByClassAndSubject(String className, Integer subjectId);

    /**
     * 查询所有成绩
     * @return 成绩列表
     */
    List<Score> getAllScores();

    /**
     * 获取成绩统计信息
     * @param className 班级名称（可选）
     * @param subjectId 科目ID（可选）
     * @return 统计信息（平均分、最高分、最低分等）
     */
    Map<String, Object> getStatistics(String className, Integer subjectId);
}
