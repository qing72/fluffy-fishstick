package com.school.score.controller;

import com.school.score.common.Result;
import com.school.score.entity.Student;
import com.school.score.entity.Subject;
import com.school.score.entity.User;
import com.school.score.service.AdminService;
import com.school.score.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 管理员控制器
 * 处理用户管理、学生管理、科目管理等请求
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private UserService userService;

    // ========== 用户管理 ==========

    /**
     * 查询所有用户
     * @param session HTTP会话
     * @return 用户列表
     */
    @GetMapping("/user/list")
    public Result<List<User>> getAllUsers(HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        List<User> users = userService.getAllUsers();
        return Result.success(users);
    }

    /**
     * 新增用户
     * @param user 用户对象
     * @param session HTTP会话
     * @return 新增结果
     */
    @PostMapping("/user")
    public Result<Void> addUser(@RequestBody User user, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限：只有管理员可以添加用户");
        }

        boolean success = userService.addUser(user);
        return success ? Result.success("用户添加成功") : Result.error("用户添加失败，用户名可能已存在");
    }

    /**
     * 更新用户信息
     * @param user 用户对象
     * @param session HTTP会话
     * @return 更新结果
     */
    @PutMapping("/user")
    public Result<Void> updateUser(@RequestBody User user, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        boolean success = userService.updateUser(user);
        return success ? Result.success("用户更新成功") : Result.error("用户更新失败");
    }

    /**
     * 删除用户
     * @param userId 用户ID
     * @param session HTTP会话
     * @return 删除结果
     */
    @DeleteMapping("/user/{userId}")
    public Result<Void> deleteUser(@PathVariable Integer userId, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        boolean success = userService.deleteUser(userId);
        return success ? Result.success("用户删除成功") : Result.error("用户删除失败");
    }

    // ========== 学生管理 ==========

    /**
     * 查询所有学生
     * @param session HTTP会话
     * @return 学生列表
     */
    @GetMapping("/student/list")
    public Result<List<Student>> getAllStudents(HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        List<Student> students = adminService.getAllStudents();
        return Result.success(students);
    }

    /**
     * 根据班级查询学生
     * @param className 班级名称
     * @return 学生列表
     */
    @GetMapping("/student/class/{className}")
    public Result<List<Student>> getStudentsByClass(@PathVariable String className) {
        List<Student> students = adminService.getStudentsByClass(className);
        return Result.success(students);
    }

    /**
     * 新增学生
     * @param student 学生对象
     * @param session HTTP会话
     * @return 新增结果
     */
    @PostMapping("/student")
    public Result<Void> addStudent(@RequestBody Student student, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        try {
            boolean success = adminService.addStudent(student);
            return success ? Result.success("学生添加成功") : Result.error("学生添加失败");
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 更新学生信息
     * @param student 学生对象
     * @param session HTTP会话
     * @return 更新结果
     */
    @PutMapping("/student")
    public Result<Void> updateStudent(@RequestBody Student student, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        boolean success = adminService.updateStudent(student);
        return success ? Result.success("学生更新成功") : Result.error("学生更新失败");
    }

    /**
     * 删除学生
     * @param studentId 学生ID
     * @param session HTTP会话
     * @return 删除结果
     */
    @DeleteMapping("/student/{studentId}")
    public Result<Void> deleteStudent(@PathVariable Integer studentId, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        boolean success = adminService.deleteStudent(studentId);
        return success ? Result.success("学生删除成功") : Result.error("学生删除失败");
    }

    // ========== 科目管理 ==========

    /**
     * 查询所有科目
     * @return 科目列表
     */
    @GetMapping("/subject/list")
    public Result<List<Subject>> getAllSubjects() {
        List<Subject> subjects = adminService.getAllSubjects();
        return Result.success(subjects);
    }

    /**
     * 新增科目
     * @param subject 科目对象
     * @param session HTTP会话
     * @return 新增结果
     */
    @PostMapping("/subject")
    public Result<Void> addSubject(@RequestBody Subject subject, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        boolean success = adminService.addSubject(subject);
        return success ? Result.success("科目添加成功") : Result.error("科目添加失败");
    }

    /**
     * 更新科目
     * @param subject 科目对象
     * @param session HTTP会话
     * @return 更新结果
     */
    @PutMapping("/subject")
    public Result<Void> updateSubject(@RequestBody Subject subject, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        boolean success = adminService.updateSubject(subject);
        return success ? Result.success("科目更新成功") : Result.error("科目更新失败");
    }

    /**
     * 删除科目
     * @param subjectId 科目ID
     * @param session HTTP会话
     * @return 删除结果
     */
    @DeleteMapping("/subject/{subjectId}")
    public Result<Void> deleteSubject(@PathVariable Integer subjectId, HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }
        if (!"admin".equals(currentUser.getRole())) {
            return Result.error(403, "无权限");
        }

        boolean success = adminService.deleteSubject(subjectId);
        return success ? Result.success("科目删除成功") : Result.error("科目删除失败");
    }
}
