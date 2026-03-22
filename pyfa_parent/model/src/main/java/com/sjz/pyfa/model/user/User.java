package com.sjz.pyfa.model.user;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sjz.pyfa.model.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * 用户
 *
 * @author lzq
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@ApiModel(description = "用户实体类")
@TableName("user")
@ToString
public class User extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "账号")
    @TableField("username")
    private String username;


    @ApiModelProperty(value = "密码")
    @TableField("password")
    private String password;



    @ApiModelProperty(value = "姓名")
    @TableField("name")
    private String name;

    @ApiModelProperty(value = "用户类型")
    @TableField("admin")
    private String admin;

    @ApiModelProperty(value = "邮箱")
    @TableField("email")
    private String email;

    @ApiModelProperty(value = "团队")
    @TableField("team")
    private String team;

    @ApiModelProperty(value = "学院")
    @TableField("school")
    private String school;

    @ApiModelProperty(value = "编号")
    @TableField("number")
    private String number;
}
