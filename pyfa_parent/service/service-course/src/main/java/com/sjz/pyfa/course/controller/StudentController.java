package com.sjz.pyfa.course.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sjz.pyfa.common.result.Result;
import com.sjz.pyfa.common.result.ResultCodeEnum;
import com.sjz.pyfa.course.service.StudentService;
import com.sjz.pyfa.model.course.Course;
import com.sjz.pyfa.model.course.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/2 16:05
 */
@Slf4j
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/student/") //没测试
public class StudentController {
    @Autowired
    private StudentService studentService;

    /**
     * 根据姓名查找学生,应该是list，不能确保名字查到的学生只有一个
     */
    @GetMapping("/list")
    public Result<List<Student>> listByModule(@RequestParam("name")String name){
        //条件构造器
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Student::getName,name);
        List<Student> students = studentService.list(queryWrapper);
        return Result.ok(students);
    }

    /**
     * 删除当前学生信息
     * 删除之前要判断是否有培养方案，有培养方案则不能删除
     */
    @DeleteMapping("/delete")
    public Result deleteStudent(@RequestParam("number")String number){
        //

        //中间逻辑

        //
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Student::getNumber,number);
        studentService.remove(queryWrapper);
        return Result.ok();
    }

    /**
     * 修改当前学生信息
     * 学号不能修改，id不能修改，专业和班级修改的话有限制，如果已有培养方案，换专业会影响出口课程
     */
    @PutMapping("/update")
    public Result updateStudent(@RequestBody Student student){
        //

        //中间逻辑

        //
//        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
//        queryWrapper.eq(Student::getNumber,student.getNumber());
        //不需要queryWrapper？
        studentService.updateById(student);
        Student student1 = studentService.getById(student.getId());//将修改后的学生信息返回
        return Result.ok(student1);
    }

    /**
     * 添加学生信息
     */
    @PostMapping("/add")
    public Result<Student> addCourse(@RequestBody Student addStudent){
        // 先查询该学号是否已存在
        String number = addStudent.getNumber();
        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Student::getNumber, number);
        Student existStudent = studentService.getOne(queryWrapper);//如果数据据里已有两多个数据那么也会报错，因为getOne
        if (existStudent != null) {
            log.warn("该学号的学生已存在，学号为：{}", number);
            return Result.fail(ResultCodeEnum.FAIL);
        }
        // 添加新学生记录
        studentService.save(addStudent);
        log.info("添加学生成功");
        return Result.ok(addStudent);
    }

}
