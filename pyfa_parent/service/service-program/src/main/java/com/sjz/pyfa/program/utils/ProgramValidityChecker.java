package com.sjz.pyfa.program.utils;

import com.sjz.pyfa.model.course.Course;
import com.sjz.pyfa.model.program.Program;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/12 14:13
 */
public class ProgramValidityChecker {
    public static String isComplete(Program program){
        StringBuilder errInfo=new StringBuilder();

        List<Course> courseList= program.getCourseList();

        double sum1=0;//通识教育课程必修
        double sum2=0;//通识教育课程选修
        double sum3=0;//数理基础必修
        double sum10=0;//数理基础限修
        double sum4=0;//学科基础
        double sum5=0;//主干课
        double sum6=0;//选修课
//        double sum7=0;//实践环节必修
//        double sum8=0;//实践环节自选
        double sum9=0;//创新创业自主学分
        double sum11=0;//实践环节
        double sum=0;//学分总计

        sum1 = courseList.stream()
                .filter(course -> "通识教育课程".equals(course.getClassification()))
                .filter(course -> "必修".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum1<29){
            double lack=29-sum1;
            errInfo.append("通识教育课程必修学分不足！还差").append(lack).append("学分\n");
        }
        sum2 = courseList.stream()
                .filter(course -> "通识教育课程".equals(course.getClassification()))
                .filter(course -> "选修".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum2<1.5){
            double lack=1.5-sum2;
            errInfo.append("通识教育课程选修学分不足！还差").append(lack).append("学分\n");
        }
        sum3 = courseList.stream()
                .filter(course -> "数理基础课".equals(course.getClassification()))
                .filter(course -> "必修".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum3<20.5){
            double lack=20.5-sum3;
            errInfo.append("数理基础必修学分不足！还差").append(lack).append("学分\n");
        }
        sum10 = courseList.stream()
                .filter(course -> "数理基础课".equals(course.getClassification()))
                .filter(course -> "限修".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum10<7.5){
            double lack=7.5-sum10;
            errInfo.append("数理基础限修学分不足！还差").append(lack).append("学分\n");
        }
        sum4 = courseList.stream()
                .filter(course -> "学科基础".equals(course.getClassification()))
                //.filter(course -> "限修".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum4<14.5){
            double lack=14.5-sum4;
            errInfo.append("学科基础学分不足！还差").append(lack).append("学分\n");
        }
        sum5 = courseList.stream()
                .filter(course -> "主干课".equals(course.getClassification()))
                //.filter(course -> "必修".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum5<25){
            double lack=25-sum5;
            errInfo.append("主干课学分不足！还差").append(lack).append("学分\n");
        }
        sum6 = courseList.stream()
                .filter(course -> "选修课".equals(course.getClassification()))
                //.filter(course -> "选修".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum6<12){
            double lack=12-sum6;
            errInfo.append("选修课学分不足！还差").append(lack).append("学分\n");
        }
        //实践环节的课程没告诉哪些是必修哪些是限修，没法算
        sum11 = courseList.stream()
                .filter(course -> "实践环节".equals(course.getClassification()))
                //.filter(course -> "必修".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum11<38.5){
            double lack=38.5-sum1;
            errInfo.append("实践环节学分不足！还差").append(lack).append("学分\n");
        }
//        sum7 = courseList.stream()
//                .filter(course -> "实践环节".equals(course.getClassification()))
//                .filter(course -> "必修".equals(course.getType()))
//                .mapToDouble(Course::getCrs)
//                .sum();
//        if(sum7<20.5){
//            double lack=20.5-sum7;
//            errInfo.append("实践环节必修学分不足！还差").append(lack).append("学分\n");
//        }
//        sum8 = courseList.stream()
//                .filter(course -> "实践环节".equals(course.getClassification()))
//                .filter(course -> "自选".equals(course.getType()))
//                .mapToDouble(Course::getCrs)
//                .sum();
//        if(sum8<18){
//            double lack=18-sum8;
//            errInfo.append("实践环节自选学分不足！还差").append(lack).append("学分\n");
//        }
        sum9 = courseList.stream()
                .filter(course -> "创新创业".equals(course.getClassification()))
                //.filter(course -> "自主学分".equals(course.getType()))
                .mapToDouble(Course::getCrs)
                .sum();
        if(sum9<5){
            double lack=5-sum9;
            errInfo.append("创新创业学分不足！还差").append(lack).append("学分\n");
        }
        sum = sum1 + sum2 + sum3 + sum4 + sum5 + sum6 + sum9+sum10+sum11;
        if(sum<160){
            double lack=160-sum;
            errInfo.append("总学分不足！还差").append(lack).append("学分\n");
        }

        System.out.println(errInfo.toString());

        //如果是完整的就返回""，如果是不完整的就返回提示信息
        return errInfo.toString();
    }

}
