package com.school.score.entity;

import lombok.Data;
import java.util.Date;

/**
 * 成绩实体类
 * 对应数据库表：score
 */
@Data
public class Score {

    /** 成绩ID（主键，自增） */
    private Integer scoreId;

    /** 学生ID（外键） */
    private Integer studentId;

    /** 科目ID（外键） */
    private Integer subjectId;

    /** 成绩（0-100） */
    private Double score;

    /** 录入教师ID */
    private Integer teacherId;

    /** 录入时间 */
    private Date createTime;

    /** 更新时间 */
    private Date updateTime;

    /** 备注 */
    private String remark;

    // ========== 关联查询字段 ==========

    /** 学生姓名（关联查询） */
    private String studentName;

    /** 学号（关联查询） */
    private String studentNo;

    /** 科目名称（关联查询） */
    private String subjectName;

    /** 教师姓名（关联查询） */
    private String teacherName;

    /** 班级名称（关联查询） */
    private String className;
}
