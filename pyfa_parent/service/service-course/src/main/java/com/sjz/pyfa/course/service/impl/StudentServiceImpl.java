package com.sjz.pyfa.course.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sjz.pyfa.course.mapper.StudentMapper;
import com.sjz.pyfa.course.service.StudentService;
import com.sjz.pyfa.model.course.Student;
import org.springframework.stereotype.Service;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/2 16:07
 */
@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {
}
