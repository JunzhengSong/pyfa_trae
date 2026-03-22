package com.sjz.pyfa.model.course;

import com.sjz.pyfa.model.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author sjz
 * @version 1.0
 * @description 课程实体类
 * @date 2023/5/2 15:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString
public class Course extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String classification;

    private String code;

    private String courseName;

    private Double crs;

    private String hrs;

    private String lec;

    private  String lab;

    private String labRes;

    private String  dis;

    private String exp;

    private String prerequisiteCourses;

    private String crs1;

    private String crs2;

    private String crs3;

    private String crs4;

    private String crs5;

    private String crs6;

    private String crs7;

    private String crs8;

    private String school;

    private String module;

    private String type;

    private String campus;
}
