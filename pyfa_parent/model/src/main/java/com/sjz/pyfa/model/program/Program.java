package com.sjz.pyfa.model.program;

import com.sjz.pyfa.model.base.BaseMongoEntity;
import com.sjz.pyfa.model.course.Course;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

/**
 * @author sjz
 * @version 1.0
 * @description TODO
 * @date 2023/5/5 14:26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString
@Document("program")
public class Program extends BaseMongoEntity {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "学号")
    @Indexed
    private String number;

    @ApiModelProperty(value = "学生姓名")
    private String name;

    @ApiModelProperty(value = "出口专业")
    private String major;
    @ApiModelProperty(value = "所在团队")
    private String team;

    @ApiModelProperty(value = "责任导师")
    private String supervisor;

    @ApiModelProperty(value = "是否完整")
    private String isComplete;
    private List<Course> courseList;


}