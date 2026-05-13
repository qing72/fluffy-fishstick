package com.school.score.service.impl;

import com.school.score.dao.ScoreMapper;
import com.school.score.entity.Score;
import com.school.score.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 成绩服务实现类
 */
@Service
public class ScoreServiceImpl implements ScoreService {

    @Autowired
    private ScoreMapper scoreMapper;

    @Override
    public boolean addScore(Score score) {
        // 1. 验证成绩范围（0-100）
        if (score.getScore() == null || score.getScore() < 0 || score.getScore() > 100) {
            throw new IllegalArgumentException("成绩必须在0-100之间");
        }
        // 2. 验证学生ID和科目ID不为空
        if (score.getStudentId() == null || score.getSubjectId() == null) {
            throw new IllegalArgumentException("学生ID和科目ID不能为空");
        }
        // 3. 验证教师ID不为空
        if (score.getTeacherId() == null) {
            throw new IllegalArgumentException("录入教师ID不能为空");
        }
        // 4. 插入数据库
        return scoreMapper.insert(score) > 0;
    }

    @Override
    public boolean updateScore(Score score) {
        // 1. 验证成绩范围
        if (score.getScore() != null && (score.getScore() < 0 || score.getScore() > 100)) {
            throw new IllegalArgumentException("成绩必须在0-100之间");
        }
        // 2. 更新数据库
        return scoreMapper.update(score) > 0;
    }

    @Override
    public boolean deleteScore(Integer scoreId) {
        if (scoreId == null) {
            throw new IllegalArgumentException("成绩ID不能为空");
        }
        return scoreMapper.deleteByScoreId(scoreId) > 0;
    }

    @Override
    public Score getScoreById(Integer scoreId) {
        return scoreMapper.findByScoreId(scoreId);
    }

    @Override
    public List<Score> getScoresByStudentId(Integer studentId) {
        return scoreMapper.findByStudentId(studentId);
    }

    @Override
    public List<Score> getScoresBySubjectId(Integer subjectId) {
        return scoreMapper.findBySubjectId(subjectId);
    }

    @Override
    public List<Score> getScoresByClassAndSubject(String className, Integer subjectId) {
        Map<String, Object> params = new HashMap<>();
        if (className != null && !className.isEmpty()) {
            params.put("className", className);
        }
        if (subjectId != null) {
            params.put("subjectId", subjectId);
        }
        return scoreMapper.findByClassAndSubject(params);
    }

    @Override
    public List<Score> getAllScores() {
        return scoreMapper.findAll();
    }

    @Override
    public Map<String, Object> getStatistics(String className, Integer subjectId) {
        Map<String, Object> params = new HashMap<>();
        if (className != null && !className.isEmpty()) {
            params.put("className", className);
        }
        if (subjectId != null) {
            params.put("subjectId", subjectId);
        }
        return scoreMapper.getStatistics(params);
    }
}
