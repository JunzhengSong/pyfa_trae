package com.sjz.pyfa.program.utils;

import com.sjz.pyfa.model.course.Course;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/13 19:35
 */
public class CourseSorter {
    public static List<Course> sortCourses(List<Course> courseList) {
        Collections.sort(courseList, new Comparator<Course>() {
            @Override
            public int compare(Course o1, Course o2) {
                // 按照classification的优先级进行比较
                int result = 0;
                switch (o1.getClassification()) {
                    case "通识教育课程":
                        result = -7;
                        break;
                    case "数理基础课":
                        result = -6;
                        break;
                    case "学科基础":
                        result = -5;
                        break;
                    case "以研代学":
                        result = -4;
                        break;
                    case "选修课":
                        result = -3;
                        break;
                    case "创新创业":
                        result = -2;
                        break;
                    case "实践环节":
                        result = -1;
                        break;
                    default:
                        break;
                }
                result = result - getTypePriority(o1.getType()) + getTypePriority(o2.getType());
                if (result == 0) {
                    result = o1.getCourseName().compareTo(o2.getCourseName());
                }
                return result;
            }

            private int getTypePriority(String type) {
                if ("必修".equals(type)) {
                    return 3;
                } else if ("选修".equals(type)) {
                    return 2;
                } else if ("限修".equals(type)) {
                    return 1;
                } else {
                    return 0;
                }
            }
        });
        System.out.println("排序后的courseList为");
        System.out.println(courseList);
        return courseList;
    }

}
