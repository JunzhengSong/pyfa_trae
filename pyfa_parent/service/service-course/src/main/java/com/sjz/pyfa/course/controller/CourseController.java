package com.sjz.pyfa.course.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.api.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sjz.pyfa.common.exception.CusException;
import com.sjz.pyfa.common.result.Result;
import com.sjz.pyfa.course.service.CourseService;
import com.sjz.pyfa.model.course.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static com.sjz.pyfa.common.result.ResultCodeEnum.FAIL;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/2 16:04
 */
@Slf4j
@RestController
@RequestMapping("/course")
@CrossOrigin(origins = "*")
public class CourseController {
    @Autowired
    private CourseService courseService;

    /**
     * 添加一条课程信息
     * POST localhost:8160/course/add
     * 课程信息在body里以json格式发送
     * id有自增和雪花两个方案
     */
    @PostMapping("/add")
    public Result<Course> addCourse(@RequestBody Course addCourse){
            courseService.save(addCourse);
            log.info("添加课程成功");
            return Result.ok(addCourse);
    }

    @PostMapping("/addList")
    public Result<List<Course>> addCourseList(@RequestBody List<Course> courses){
        List<Course> savedCourses = new ArrayList<>();
        System.out.println("成功获取到courselist了吗？");//xlsx里course_name和实体类里的courseName没有映射，实体类里的courseName和表里的course_name有映射，前面缺了，所以为null
        System.out.println(courses);
        for (Course course : courses) {
            courseService.save(course);
            savedCourses.add(course);
        }
        log.info("成功添加多个课程");
        return Result.ok(savedCourses);
    }
    /**
     * 删除一条课程信息
     * 逻辑删除，删除之后is_deleted=1
     * DELETE localhost:8160/course/delete?id=278
     */
    @DeleteMapping("/delete")
    public Result<Course> deleteCourse(@RequestParam("id") Long id){
        if(id==null){
            throw new CusException(FAIL);
        }
        //System.out.println("要删除的课程id是？");
        Course course=courseService.getById(id);
        //System.out.println("要删除的课程是？");
        //能正常删除，出现异常是url错了，没写id
        if(course==null){
            throw new CusException(FAIL);
        }
        courseService.removeById(id);
        return Result.ok();
    }

    /**
     * 修改一条课程信息
     * 先查到课程，获取到课程id和其他信息，id隐藏不显示，其他信息显示并且可以修改
     * PUT localhost:8160/course/update
     */
    @PutMapping("/update")
    public Result<Course> update(@RequestBody Course course){
        if(course==null){
            throw new CusException(FAIL);
        }
        courseService.updateById(course);
        return Result.ok(course);
    }

    /**
     * 根据课程类型查询   传入的参数是课程类型
     * 查询 通识教育课程、数理基础、学科基础等不含module的课程时，直接使用这个
     * 根据课程类型查询成功 GET localhost:8160/course/list/classification?classification=选修课
     */
    @GetMapping("/list/classification")
    public Result<List<Course>> list(@RequestParam("classification")String classification){
        //条件构造器
        LambdaQueryWrapper<Course> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Course::getClassification,classification);
        List<Course> courses = courseService.list(queryWrapper);
        log.info("收到了/list/classification 请求");
        return Result.ok(courses);
    }


    /**
     * 根据课程类型查询   传入的参数是课程类型  module为空
     * 查询 通识教育课程、数理基础、学科基础等不含module的课程时，直接使用这个
     * 根据课程类型查询成功 GET localhost:8160/course/list/classification?classification=选修课
     */
    @GetMapping("/list/classification2")
    public Result<List<Course>> list2(@RequestParam("classification")String classification){
        //条件构造器
        LambdaQueryWrapper<Course> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Course::getClassification,classification);
        queryWrapper.isNull(Course::getModule);
        List<Course> courses = courseService.list(queryWrapper);
        log.info("收到了/list/classification 请求");
        return Result.ok(courses);
    }


    /**
     * 专业主干课等需要按module查询的课
     * 包括人工智能与信息技术模块、资源演化智能分析模块、深地深海勘探模块、人居环境与宜居地球模块、交叉模块
     * 按模块查询成功 GET localhost:8160/course/list/module?module=人工智能与信息技术模块
     *
     */
    @GetMapping("/list/module")
    public Result<List<Course>> listByModule(@RequestParam("module")String module){
        //条件构造器
        LambdaQueryWrapper<Course> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Course::getModule,module);
        List<Course> courses = courseService.list(queryWrapper);
        return Result.ok(courses);
    }

    /**
     * 根据课程类型和module查询
     */
    @GetMapping("/list/module2")
    public  Result<List<Course>> listByClassificationAndModule(@RequestParam("classification")String classification, @RequestParam("module")String module){
        //条件构造器
        LambdaQueryWrapper<Course> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Course::getClassification,classification);
        queryWrapper.eq(Course::getModule,module);
        List<Course> courses = courseService.list(queryWrapper);
        return Result.ok(courses);
    }


    /**
     * 根据名称查询
     * GET localhost:8160/course/list?page=2&limit=10 筛选条件写在json里
     * 分页查询假设成功吧，不确定分页成功没有
     * 选择筛选条件怎么实现呢？ 包括课程类型和开设院系吧 已实现 √
     * 这里应该使用逻辑分页查询
     */
    //不分页的
    @GetMapping("/list")
    public Result listByName(@RequestParam("courseName") String courseName, @RequestParam("classification")String classification){
        QueryWrapper<Course> wrapper = new QueryWrapper<>();
        if(!StringUtils.isEmpty(courseName)){
            wrapper.like("course_name",courseName);
        }
        else{
            System.out.println("courseName为空");
        }
        if(!StringUtils.isEmpty(classification)&& !classification.equals("不限类型")){
            wrapper.eq("classification",classification);
        }
        else{
            System.out.println("type为空");
        }
        List<Course> courses = courseService.list(wrapper);
        //既没有分页，也没有筛选
        return Result.ok(courses);
    }


//    @GetMapping("/list")
//    public Result listByName(@RequestParam("page") Long page, @RequestParam("limit") Long limit,@RequestParam("name") String name, @RequestParam("classification")String classification){
//        //传入参数为分页参数和course类，类里包括名字，然后判断其他字段是否为空，不为空的话要相等，ok
//        Course course= new Course();
//        course.setCourseName(name);
//        course.setClassification(classification);
//        Page<Course> pageParam = new Page<>(page,limit);
//        System.out.println("pageparm为"+page+" "+limit+"   "+pageParam.toString());
//        Page<Course> pageModel = courseService.selectPage(pageParam,course);
//        //既没有分页，也没有筛选
//        return Result.ok(pageModel);
//    }


    /**
     * 应该还有一个解析excel添加课程的功能后面再加
     */
//    @PostMapping("/upload")
//    public Result uploadCourse(){return Result.ok();}
}
