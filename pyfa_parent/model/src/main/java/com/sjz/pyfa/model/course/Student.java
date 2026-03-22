package com.sjz.pyfa.model.course;

import com.sjz.pyfa.model.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author sjz
 * @version 1.0
 * @description 学生实体类
 * @date 2023/5/2 15:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString
public class Student extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private String number;

    private String name;

    private String clazz;//班级

    private String major;//出口专业

    private String team;//所在团队 group是保留字报错

    private String supervisor;//导师


}
