package com.school.score.entity;

import lombok.Data;
import java.util.Date;

/**
 * 科目实体类
 * 对应数据库表：subject
 */
@Data
public class Subject {

    /** 科目ID（主键，自增） */
    private Integer subjectId;

    /** 科目名称（非空） */
    private String subjectName;

    /** 科目编码（唯一） */
    private String subjectCode;

    /** 学分 */
    private Double credit;

    /** 学期 */
    private String semester;

    /** 创建时间 */
    private Date createTime;

    /** 更新时间 */
    private Date updateTime;
}
