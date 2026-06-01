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
        Map<String, Object> rawStats = scoreMapper.getStatistics(params);

        // 转换蛇形命名为驼峰命名（MyBatis Map类型不自动转换）
        Map<String, Object> result = new HashMap<>();
        result.put("avgScore", rawStats.get("avg_score"));
        result.put("maxScore", rawStats.get("max_score"));
        result.put("minScore", rawStats.get("min_score"));
        result.put("totalCount", rawStats.get("total_count"));
        result.put("stdDev", rawStats.get("std_dev"));

        // 查询分数段分布
        Map<String, Integer> distribution = new HashMap<>();
        List<Score> allScores;
        if (className != null || subjectId != null) {
            allScores = getScoresByClassAndSubject(className, subjectId);
        } else {
            allScores = getAllScores();
        }
        int excellent = 0, good = 0, medium = 0, pass = 0, fail = 0;
        for (Score s : allScores) {
            double sc = s.getScore();
            if (sc >= 90) excellent++;
            else if (sc >= 80) good++;
            else if (sc >= 70) medium++;
            else if (sc >= 60) pass++;
            else fail++;
        }
        distribution.put("优秀(90-100)", excellent);
        distribution.put("良好(80-89)", good);
        distribution.put("中等(70-79)", medium);
        distribution.put("及格(60-69)", pass);
        distribution.put("不及格(<60)", fail);
        result.put("distribution", distribution);

        return result;
    }
}
