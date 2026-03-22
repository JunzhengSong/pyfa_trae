package com.sjz.pyfa.user.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.api.R;
import com.sjz.pyfa.common.result.Result;
import com.sjz.pyfa.common.result.ResultCodeEnum;
import com.sjz.pyfa.model.course.Student;
import com.sjz.pyfa.model.user.User;
import com.sjz.pyfa.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.List;

import static org.reflections.Reflections.log;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/2 16:21
 */
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/user/")
public class UserController {
    @Autowired
    private UserService userService;


    /***
     *
     *
     *
     * 信息管理
     */


    /**
     * 根据姓名查找导师,应该是list，不能确保名字查到的学生只有一个
     */
    @GetMapping("/list")
    public Result<List<User>> listByName(@RequestParam("name")String name){
        //条件构造器
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getName,name);
        List<User> users = userService.list(queryWrapper);
        return Result.ok(users);
    }

    /**
     * 应该不能删除吧？不提供对外接口
     * 删除当前导师信息
     * 删除之前要判断是否有培养方案，有培养方案则不能删除
     */
    @DeleteMapping("/delete")
    public Result deleteUser(@RequestParam("id")String id){
        //
        userService.removeById(id);
        return Result.ok();
    }

    /**
     * 修改当前学生信息
     * 学号不能修改，id不能修改，专业和班级修改的话有限制，如果已有培养方案，换专业会影响出口课程
     */
    @PutMapping("/update")
    public Result updateUser(@RequestBody User user){
        //

        //中间逻辑

        //
//        LambdaQueryWrapper<Student> queryWrapper = new LambdaQueryWrapper<>();
//        queryWrapper.eq(Student::getNumber,student.getNumber());
        //不需要queryWrapper？
        userService.updateById(user);
        User user1 = userService.getById(user.getId());
        return Result.ok(user1);
    }

    /**
     * 添加导师信息
     */
    @PostMapping("/add")
    public Result<User> addUser(@RequestBody User addUser){
        // 先查询该工号是否已存在
        String number = addUser.getNumber();
        String name = addUser.getName();
        String password = addUser.getPassword();
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getNumber, number);
        if(number!=null&&!number.equals("0")){
        User existUser = userService.getOne(queryWrapper);
        if (existUser != null) {
            log.warn("该老师的学生已存在，学号为：{}", number);
            return Result.fail(ResultCodeEnum.FAIL);
        }

        }
        //设置管理员权限为0
        addUser.setAdmin("0");
        //如果没有设置用户名 默认为姓名

        if(name==null||name.equals("")){
            addUser.setUsername(addUser.getName());
        }
        //如果没有密码 设置默认密码
        if(password==null||password.equals("")){
            addUser.setPassword("cug123456");
        }
        // 添加老师记录
        userService.save(addUser);
        log.info("添加学生成功");
        return Result.ok(addUser);
    }




    /**
     * 注册登录相关
     *
     *
     *
     *
     *
     */


    /**
     * 登录
     */
    //发送post请求
    @PostMapping("/login")
    public Result<User> login(HttpServletRequest request, @RequestBody User user) {
        String password = user.getPassword();
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        String test="123456";
        System.out.println("123456的加密为？"+DigestUtils.md5DigestAsHex(test.getBytes()));
        //这部分就是MP
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        User usr = userService.getOne(wrapper);
        if (usr == null) {
            log.info("user为null！");
            return Result.fail(ResultCodeEnum.LOGIN_EMPTY_USER);
        }
        if (!usr.getPassword().equals(password)) {
            log.info("密码不正确！");
            return Result.fail(ResultCodeEnum.LOGIN_PASSWORD_ERROR);
        }

        //存个Session，只存个id就行了
        request.getSession().setAttribute("user", usr.getId());
        log.info(request.getSession().toString());
        return Result.ok(usr);
    }

    /**
     * 注册
     */
    @PostMapping("/register")
    @ResponseBody
    public Result register(@RequestBody User user){//这里需要requestBody接收json类
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, user.getUsername());
        User registerUser = userService.getOne(queryWrapper);
        String unencryptedPassword=user.getPassword();
        log.info("获取到user了吗？"+user);
        user.setPassword(DigestUtils.md5DigestAsHex(unencryptedPassword.getBytes()));
        if(registerUser != null){
            return Result.fail();
        }
        userService.save(user);
        return Result.ok(user);
    }

    /**
     * 退出
     */
    @PostMapping("/logout")
    public Result<String> logout(HttpServletRequest request) {
        request.getSession().removeAttribute("user");
        log.info(request.getSession().toString());
        return Result.ok("退出成功");
    }

}
