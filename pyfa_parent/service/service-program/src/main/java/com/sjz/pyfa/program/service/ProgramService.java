//package com.sjz.pyfa.program.service;
//
//import com.sjz.pyfa.model.course.Course;
//import com.sjz.pyfa.model.program.Program;
//import com.sjz.pyfa.model.course.Student;
//import com.sjz.pyfa.program.repository.ProgramRepository;
//import lombok.extern.slf4j.Slf4j;
//import org.ehcache.core.statistics.SourceStatistic;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.mongodb.core.MongoTemplate;
//import org.springframework.stereotype.Service;
//
//import javax.annotation.Resource;
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.List;
//
///**
// * @author sjz
// * @version 1.0
// * @description TODO
// * @date 2023/5/5 15:32
// */
//
//@Service
//@Slf4j
//public class ProgramService {
//    /** 设置集合名称 */
//    private static final String COLLECTION_NAME = "pyfa_program";
//
//    @Autowired
//    private ProgramRepository programRepository;
//
//
//    /**
//     * 新建一个培养方案
//
//     */
//    public Program createProgram(Student student){
//        Program program=new Program();
//        program.setName(student.getName());
//        program.setNumber(student.getNumber());
////        Course course=new Course();
////        course.setCode("1234");
////        course.setCourseName("name1");
////        program.setCourseList(Collections.singletonList(course));
//
//        programRepository.insert(program);
//        return program;
//    }
//
//    /**
//     * 向已有的培养方案的courseList里面添加课程
//     * 浏览器里应该保存了当前学生培养方案的id
//     */
//    public Program addToProgram(Course course, String id){
//        Program program=programRepository.getProgramById(id);
//
////        System.out.println("service里面传入的course完整吗?"+course.toString());
//        if(program.getCourseList()==null){//如果courseList为空
//            List<Course> courseList = new ArrayList<>();
//            courseList.add(course);
//            program.setCourseList(courseList);
//            programRepository.save(program);
//            return program;
//        }
//
//        if(program.getCourseList().contains(course)){   //需要重写方法，因为从mongo中取到的课程，和你http传入的课程是两个对象，不相等
//            System.out.println("培养方案里面已经有这门课程，无法重复添加");
//            return program;
//        }
//        program.getCourseList().add(course);
//
//        programRepository.save(program);
//        return program;
//    }
//
//
//    /**
//     * 从courseList里面删除一条课程
//     * 怎么从courseList里面删除一条课程呢？ ok了目前
//     * @param courseCode 课程编号
//     * @param id 培养方案id
//     * @return 培养方案
//     */
//    public Program deleteFromProgram(String courseCode, String id){
//        Program program=programRepository.getProgramById(id);
////        System.out.println("通过id获取到的课表里面的信息为:"+program.toString());
////        System.out.println();
////        System.out.println();
//        ArrayList<Course> arrayList=(ArrayList<Course>) program.getCourseList();
////        if(arrayList.removeIf(course -> course.getCode().equals(courseCode))){
////            System.out.println("能根据code从arraylist里面删除课程");
////        };
////        System.out.println("arraylist 打印出来课程内容是？"+arrayList.toString());
//        //能获取到正确的courseList
//
//        System.out.println("courseCode是多少？"+courseCode);//courseCode也是对的
//
//
////        Course course=program.getCourseList
//        /*通过removeIf方法来移除的话为什么会空指针呢？*/
//        program.getCourseList().removeIf(course -> {
//                   try{
//                       return course.getCode().equals(courseCode);//可能抛出空指针异常   为什么courseList是对的 courseCode也是对的，从list里面移除等于code没有呢？
//                       //因为遍历的时候是从第一个开始往后比较的，第一个code是null所以就异常了不往后遍历了
//                   } catch (NullPointerException e){
//                       System.out.println("没有该课程，是null");
//                       return false;
//                   }
//        });//哪里报的空指针错误呢？
//
//
//
//        /*如果传的是一个course对象，那么可以成功从courseList里面删除*/
////        Course course=new Course();
////        course.setClassification("实践环节");
////        course.setCode("22308510");
////        course.setCourseName("计算机系统课程设计");
////        course.setCrs5("1.5");
////        program.getCourseList().remove(course);
////        program.getCourseList().remove(course);
//
//
//
//        programRepository.save(program);
//        return program;
//    }
//}
package com.sjz.pyfa.program.service;

import com.sjz.pyfa.model.course.Course;
import com.sjz.pyfa.model.course.Student;
import com.sjz.pyfa.model.program.Program;
import com.sjz.pyfa.program.repository.ProgramRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/5 15:32
 */

@Service
@Slf4j
public class ProgramService {
    /**
     * 设置集合名称
     */
    private static final String COLLECTION_NAME = "pyfa_program";

    @Autowired
    private ProgramRepository programRepository;


    /**
     * 新建一个培养方案
     */
    public Program createProgram(Student student) {
        Program program = new Program();
        program.setName(student.getName());
        program.setNumber(student.getNumber());
        program.setTeam(student.getTeam());
        program.setSupervisor(student.getSupervisor());
        program.setMajor(student.getMajor());
        program.setIsComplete("0");
//        Course course=new Course();
//        course.setCode("1234");
//        course.setCourseName("name1");
//        program.setCourseList(Collections.singletonList(course));

        programRepository.insert(program);
        return program;
    }

    /**
     * 向已有的培养方案的courseList里面添加课程
     * 浏览器里应该保存了当前学生培养方案的id
     */
    public Program addToProgram(Course course, String id) {
        Program program = programRepository.getProgramById(id);
        if(program==null){
            log.info("没有这个培养方案！");
        }
        else{
            log.info("培养方案不为null");
        }
//        System.out.println("service里面传入的course完整吗?"+course.toString());
        if (program.getCourseList() == null) {//如果courseList为空
            List<Course> courseList = new ArrayList<>();
            courseList.add(course);
            program.setCourseList(courseList);
            programRepository.save(program);
            return program;
        }
        else{
            log.info("培养方案的课程列表不为空");
        }

//        if (program.getCourseList().stream().anyMatch(course1 -> course1.getCode().equals(course.getCode()))) {
////            log.error("培养方案{}里面已经有这门课程，无法重复添加", course.getCode());
//            System.out.println("培养方案里面已经有这门课程，无法重复添加");
//            return program;
//        }


        //用什么方法来判断课程的唯一性呢？很多课程没有课程编号
        for (Course course1 : program.getCourseList()) {
            if(course1.getCode()==null||course.getCode()==null){
                log.info("培养方案里的该课程编码为空或添加的课程的课程编码为空");//跳过这门课
            }
            else if (course1.getCode().equals(course.getCode())){
                System.out.println("培养方案里面已经有这门课程，无法重复添加");
                return program;
            }
        }

//        if(program.getCourseList().contains(course)){
//            System.out.println("培养方案里面已经有这门课程，无法重复添加");
//            return program;
//        }
        program.getCourseList().add(course);

        programRepository.save(program);
        return program;
    }


    /**
     * 从courseList里面删除一条课程
     * 怎么从courseList里面删除一条课程呢？ ok了目前
     *
     * @param courseCode 课程编号
     * @param id         培养方案id
     * @return 培养方案
     */
    public Program deleteFromProgram(String courseCode, String id, String name) {

        Program program = programRepository.getProgramById(id);
//        System.out.println("通过id获取到的课表里面的信息为:"+program.toString());
//        System.out.println();
//        System.out.println();
        ArrayList<Course> arrayList = (ArrayList<Course>) program.getCourseList();
//        if(arrayList.removeIf(course -> course.getCode().equals(courseCode))){
//            System.out.println("能根据code从arraylist里面删除课程");
//        };
//        System.out.println("arraylist 打印出来课程内容是？"+arrayList.toString());
        //能获取到正确的courseList

        log.info("当前要删除的课程编号为："+courseCode);

//        Course course=program.getCourseList
        /*通过removeIf方法来移除的话为什么会空指针呢？*/
        if(courseCode!=null){
            program.getCourseList().removeIf(course -> {
                try {
                    return course.getCode().equals(courseCode);//可能抛出空指针异常   为什么courseList是对的 courseCode也是对的，从list里面移除等于code没有呢？
                    //因为遍历的时候是从第一个开始往后比较的，第一个code是null所以就异常了不往后遍历了
                } catch (NullPointerException e) {
                    //System.out.println("没有该课程，是null"); 遍历到没有课程编号的课程直接跳过就行了
                    return false;
                }
            });//哪里报的空指针错误呢？
        }
        else{//如果是没有编码的课程通过名称来删除
            program.getCourseList().removeIf(course -> {
                try {
                    return course.getCourseName().equals(name);
                } catch (NullPointerException e) {
                    //System.out.println("没有该课程，是null");
                    return false;
                }
            });
        }




        /*如果传的是一个course对象，那么可以成功从courseList里面删除*/
//        Course course=new Course();
//        course.setClassification("实践环节");
//        course.setCode("22308510");
//        course.setCourseName("计算机系统课程设计");
//        course.setCrs5("1.5");
//        program.getCourseList().remove(course);
//        program.getCourseList().remove(course);


        programRepository.save(program);
        return program;
    }

    public Program setIsComplete(String id){
        Program program = programRepository.getProgramById(id);
        program.setIsComplete("1");
        programRepository.save(program);
        return program;
    }
}