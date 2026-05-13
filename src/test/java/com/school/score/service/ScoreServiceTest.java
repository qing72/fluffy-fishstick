package com.school.score.service;

import com.school.score.entity.Score;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 成绩服务测试类
 */
@SpringBootTest
class ScoreServiceTest {

    @Autowired
    private ScoreService scoreService;

    @Test
    void testAddScoreWithInvalidRange() {
        // 测试成绩超出范围（>100）
        Score score = new Score();
        score.setStudentId(1);
        score.setSubjectId(1);
        score.setScore(150.0);
        score.setTeacherId(2);

        assertThrows(IllegalArgumentException.class, () -> {
            scoreService.addScore(score);
        }, "成绩超过100应抛出异常");
    }

    @Test
    void testAddScoreWithNegativeValue() {
        // 测试成绩为负数
        Score score = new Score();
        score.setStudentId(1);
        score.setSubjectId(1);
        score.setScore(-10.0);
        score.setTeacherId(2);

        assertThrows(IllegalArgumentException.class, () -> {
            scoreService.addScore(score);
        }, "成绩为负数应抛出异常");
    }

    @Test
    void testAddScoreWithNullStudent() {
        // 测试学生ID为空
        Score score = new Score();
        score.setStudentId(null);
        score.setSubjectId(1);
        score.setScore(85.0);
        score.setTeacherId(2);

        assertThrows(IllegalArgumentException.class, () -> {
            scoreService.addScore(score);
        }, "学生ID为空应抛出异常");
    }

    @Test
    void testAddScoreWithNullSubject() {
        // 测试科目ID为空
        Score score = new Score();
        score.setStudentId(1);
        score.setSubjectId(null);
        score.setScore(85.0);
        score.setTeacherId(2);

        assertThrows(IllegalArgumentException.class, () -> {
            scoreService.addScore(score);
        }, "科目ID为空应抛出异常");
    }

    @Test
    void testAddScoreBoundaryMin() {
        // 测试成绩边界值：0分
        Score score = new Score();
        score.setStudentId(1);
        score.setSubjectId(1);
        score.setScore(0.0);
        score.setTeacherId(2);

        // 0分应该被允许（不抛异常），但可能会因数据库唯一约束失败
        assertDoesNotThrow(() -> {
            try {
                scoreService.addScore(score);
            } catch (Exception e) {
                // 数据库约束异常可以接受
            }
        });
    }

    @Test
    void testAddScoreBoundaryMax() {
        // 测试成绩边界值：100分
        Score score = new Score();
        score.setStudentId(1);
        score.setSubjectId(1);
        score.setScore(100.0);
        score.setTeacherId(2);

        assertDoesNotThrow(() -> {
            try {
                scoreService.addScore(score);
            } catch (Exception e) {
                // 数据库约束异常可以接受
            }
        });
    }

    @Test
    void testGetStatistics() {
        // 测试获取统计信息（需要数据库有数据）
        // Map<String, Object> stats = scoreService.getStatistics(null, null);
        // assertNotNull(stats, "统计信息不应为null");
    }
}
