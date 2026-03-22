package com.sjz.pyfa.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sjz.pyfa.model.user.User;
import org.apache.ibatis.annotations.Mapper;  //别到入错mapper了


/**
 * @author lzq
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
