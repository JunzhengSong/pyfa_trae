package com.sjz.pyfa.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sjz.pyfa.model.user.User;
import com.sjz.pyfa.user.mapper.UserMapper;
import com.sjz.pyfa.user.service.UserService;
import org.springframework.stereotype.Service;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/2 16:21
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {  //Could not autowire. No beans of 'UserService' type found. impl没有implement 接口
}
