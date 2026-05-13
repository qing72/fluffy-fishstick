package com.school.score;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 学生成绩管理系统 - 启动类
 * @author AI辅助开发
 */
@SpringBootApplication
public class ScoreManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScoreManagementApplication.class, args);
        System.out.println("========================================");
        System.out.println("  学生成绩管理系统启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("========================================");
    }
}
