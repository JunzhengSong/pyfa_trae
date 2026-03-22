package com.sjz.pyfa.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sjz.pyfa.course.mapper.CourseMapper;
import com.sjz.pyfa.course.service.CourseService;
import com.sjz.pyfa.model.course.Course;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/2 16:07
 */
@Service
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {

    @Override
    public Page<Course> selectPage(Page<Course> pageParam, Course course) {
        if(ObjectUtils.isEmpty(course)){
            return null;
        }

        String courseName = course.getCourseName();//课程名称
        System.out.println("分页查询 课程名称为："+courseName);
        String school = course.getSchool();//课程开设院系
        String classification = course.getClassification();//课程类型


        QueryWrapper<Course> wrapper = new QueryWrapper<>();
        if(!StringUtils.isEmpty(courseName)){
            wrapper.like("course_name",courseName);
        }
        else{
            System.out.println("courseName为空");
        }
        if(!StringUtils.isEmpty(school)){
            wrapper.eq("school",school);
        }
        else{
            System.out.println("school为空");
        }
        if(!StringUtils.isEmpty(classification)&& !classification.equals("不限类型")){
            wrapper.eq("classification",classification);
        }
        else{
            System.out.println("type为空");
        }
        return baseMapper.selectPage(pageParam,wrapper);
    }

    @Override
    public boolean save(Course entity) {
        return super.save(entity);
    }
}
