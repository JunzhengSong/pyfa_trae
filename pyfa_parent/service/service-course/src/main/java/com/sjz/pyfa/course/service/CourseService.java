package com.sjz.pyfa.course.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sjz.pyfa.model.course.Course;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/2 16:06
 */
public interface CourseService extends IService<Course> {

    /**
     * 条件分页查询
     */
    Page<Course> selectPage(Page<Course> pageParam, Course course);


}
