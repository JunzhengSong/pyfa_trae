package com.sjz.pyfa.program.controller;

import com.sjz.pyfa.common.result.Result;
import com.sjz.pyfa.common.result.ResultCodeEnum;
import com.sjz.pyfa.model.course.Course;
import com.sjz.pyfa.model.course.Student;
import com.sjz.pyfa.model.program.Program;
import com.sjz.pyfa.program.repository.ProgramRepository;
import com.sjz.pyfa.program.service.ProgramService;
import com.sjz.pyfa.program.utils.CourseSorter;
import com.sjz.pyfa.program.utils.ProgramValidityChecker;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.validator.internal.metadata.provider.ProgrammaticMetaDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/5 14:37
 */

@Slf4j
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/program")
public class ProgramController {

    @Autowired
    private ProgramService programService;

    @Autowired
    private ProgramRepository programRepository;

    /**
     * 新建一个培养方案
     * 新建培养方案时，会选中学生，学生的参数会传给后端，包括 学生姓名、学号、出口专业
     * 后端根据学生的出口专业 新建一个培养方案文档，将该行数据的id返回
     * 往里面添加啊课程时， 通过培养方案id添加
     *
     */
    @PostMapping("/create")
    public Result createProgram(@RequestBody Student student) {

        if(programRepository.getProgramByName(student.getName())!=null){
            System.out.println("该学生已经存在培养方案！");
            return Result.ok(programRepository.getProgramByName(student.getName()));
        }
        Program program = programService.createProgram(student);

        return Result.ok(program);

    }


    /**
     * 根据姓名查找培养方案
     */
    @GetMapping("/get")
    public Result<Program> getProgram(String name) {
        Program program= programRepository.getProgramByName(name);
//        Program program= programRepository.getAllByName(name);
        log.info(program.toString());
        List<Course> courseList=program.getCourseList();

        program.setCourseList(CourseSorter.sortCourses(courseList));
        return Result.ok(program);
    }

    /**
     * 删除选中的培养方案
     * @param id 培养方案的id
     */
    @DeleteMapping("/delete")
    public Result deleteProgram(@RequestParam("id")String id){
        programRepository.deleteProgramById(id);
        return Result.ok();
    }

    /**
     * 向培养方案中添加课程
     *

     */
    @PutMapping("/add")
    public Result addCourse(@RequestBody Course addCourse, @RequestParam("id")String id) {
        log.info("调用了/program/add请求");
        if(addCourse==null){
            log.info("course为null");
            return Result.fail(ResultCodeEnum.FAIL);
        }
        log.info("course不为null");
        if(id==null){
            log.info("id为null");
        }
        else{
            log.info("id不为null");
        }
        if(addCourse.getCourseName().equals("")){
            return Result.fail(ResultCodeEnum.EMPTY_COURSE_NAME_ERROR);
        }
//        System.out.println("浏览器传给controller的数据是否完整?"+addCourse.toString());

        //判断一下培养方案里面是不是已经有了这门课程

        Program program = programService.addToProgram(addCourse,id);
        System.out.println(addCourse);
//        log.info("向培养方案中添加课程成功");

        return Result.ok(program);
    }

    /**
     * 从培养方案中删除课程
     * 有的课程没有code怎么办
     * 删除之前应该先判断培养方案里面是否有这门课？其实无所谓，反正删完肯定没了“
     */
    @DeleteMapping("/remove")
    public Result removeCourse(@RequestParam("code")String code, @RequestParam("id")String id, @RequestParam("name")String name){

        Program program=programService.deleteFromProgram(code,id,name);

        return Result.ok(program);
    }

    /**
     * 保存培养方案，判断培养方案是否完整
     */
    @PutMapping("/save")
//    public Result saveProgram(@RequestParam("id")String id){
    public Result saveProgram(@RequestBody Program program){
        //program只是为了接受参数
        String id = program.getId();
        //program1是根据id从库里查到的培养方案

        Program program1=programRepository.getProgramById(id);
        String info=ProgramValidityChecker.isComplete(program1);
        //如果收到的是""就说明完整，把完整性保存
        if(info.equals("")){
            programService.setIsComplete(id);
            return Result.ok("保存成功！");
        }
        //如果不为空，不保存，直接把提示信息返回
        return Result.ok(info);

    }
}
