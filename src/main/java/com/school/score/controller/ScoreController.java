package com.school.score.controller;

import com.school.score.common.Result;
import com.school.score.dao.StudentMapper;
import com.school.score.entity.Score;
import com.school.score.entity.Student;
import com.school.score.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

/**
 * 成绩控制器
 * 处理成绩的录入、查询、修改、统计等请求
 */
@RestController
@RequestMapping("/api/score")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    @Autowired
    private StudentMapper studentMapper;

    /**
     * 录入成绩（教师权限）
     * @param score 成绩对象
     * @param session HTTP会话
     * @return 录入结果
     */
    @PostMapping("/add")
    public Result<Void> addScore(@RequestBody Score score, HttpSession session) {
        // 1. 验证登录状态和权限
        com.school.score.entity.User currentUser =
                (com.school.score.entity.User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"teacher".equals(currentUser.getRole()) && !"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限：只有教师或管理员可以录入成绩");
        }

        try {
            // 2. 设置录入教师ID
            score.setTeacherId(currentUser.getUserId());
            // 3. 调用服务层录入成绩
            boolean success = scoreService.addScore(score);
            return success ? Result.success("成绩录入成功") : Result.error("成绩录入失败");
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 修改成绩（教师权限）
     * @param score 成绩对象（含scoreId和新成绩）
     * @param session HTTP会话
     * @return 修改结果
     */
    @PutMapping("/update")
    public Result<Void> updateScore(@RequestBody Score score, HttpSession session) {
        com.school.score.entity.User currentUser =
                (com.school.score.entity.User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"teacher".equals(currentUser.getRole()) && !"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限：只有教师或管理员可以修改成绩");
        }

        try {
            boolean success = scoreService.updateScore(score);
            return success ? Result.success("成绩修改成功") : Result.error("成绩修改失败");
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除成绩（教师/管理员权限）
     * @param scoreId 成绩ID
     * @param session HTTP会话
     * @return 删除结果
     */
    @DeleteMapping("/{scoreId}")
    public Result<Void> deleteScore(@PathVariable Integer scoreId, HttpSession session) {
        com.school.score.entity.User currentUser =
                (com.school.score.entity.User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"teacher".equals(currentUser.getRole()) && !"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        try {
            boolean success = scoreService.deleteScore(scoreId);
            return success ? Result.success("成绩删除成功") : Result.error("成绩删除失败");
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 查询学生个人成绩（学生权限）
     * @param session HTTP会话
     * @return 成绩列表
     */
    @GetMapping("/my")
    public Result<List<Score>> getMyScores(HttpSession session) {
        com.school.score.entity.User currentUser =
                (com.school.score.entity.User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        // 根据用户ID查找学生ID
        Student student = studentMapper.findByUserId(currentUser.getUserId());
        if (student == null) {
            return Result.error("未找到学生信息");
        }

        List<Score> scores = scoreService.getScoresByStudentId(student.getStudentId());
        return Result.success(scores);
    }

    /**
     * 根据科目查询成绩
     * @param subjectId 科目ID
     * @return 成绩列表
     */
    @GetMapping("/subject/{subjectId}")
    public Result<List<Score>> getScoresBySubject(@PathVariable Integer subjectId) {
        List<Score> scores = scoreService.getScoresBySubjectId(subjectId);
        return Result.success(scores);
    }

    /**
     * 根据班级和科目查询成绩
     * @param className 班级名称
     * @param subjectId 科目ID
     * @return 成绩列表
     */
    @GetMapping("/query")
    public Result<List<Score>> queryScores(
            @RequestParam(required = false) String className,
            @RequestParam(required = false) Integer subjectId) {
        List<Score> scores = scoreService.getScoresByClassAndSubject(className, subjectId);
        return Result.success(scores);
    }

    /**
     * 查询所有成绩（教师/管理员权限）
     * @param session HTTP会话
     * @return 成绩列表
     */
    @GetMapping("/all")
    public Result<List<Score>> getAllScores(HttpSession session) {
        com.school.score.entity.User currentUser =
                (com.school.score.entity.User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"teacher".equals(currentUser.getRole()) && !"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        List<Score> scores = scoreService.getAllScores();
        return Result.success(scores);
    }

    /**
     * 获取成绩统计信息
     * @param className 班级名称（可选）
     * @param subjectId 科目ID（可选）
     * @return 统计信息
     */
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatistics(
            @RequestParam(required = false) String className,
            @RequestParam(required = false) Integer subjectId) {
        Map<String, Object> statistics = scoreService.getStatistics(className, subjectId);
        return Result.success(statistics);
    }
}
