package com.sjz.pyfa.model.base;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.util.Date;

/**
 * @author sjz
 * @version 1.0
 * @description mysql对象基类
 * @date 2023/5/2 11:28
 */
@Data
@ToString
@ApiModel(description = "mysql对象基类")
public class BaseEntity implements Serializable {

    @ApiModelProperty(value = "id")
//    @TableId(type = IdType.ASSIGN_ID)
    @TableId(value = "id",type = IdType.AUTO)
    private String id;

    @ApiModelProperty(value = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @ApiModelProperty(value = "逻辑删除")
    @TableLogic
    private Integer isDeleted;

    @TableField(fill = FieldFill.INSERT)
    private Long createUser;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Long updateUser;


}
