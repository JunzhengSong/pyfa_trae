package com.sjz.pyfa.common.result;

import lombok.Getter;

/**
 * 统一返回结果状态信息类
 *
 * @author lzq
 */
@Getter
public enum ResultCodeEnum {
    // 返回结果状态枚举
    SUCCESS(200, "成功"),
    FAIL(400, "失败"),
    PARAM_ERROR(401, "参数不正确"),
    SERVICE_ERROR(402, "服务异常"),
    DATA_ERROR(403, "数据异常"),
    COURSE_REPEAT(404, "该课程已存在"),
    DELETE_FAIL(405, "删除失败"),
    COURSE_UPDATE_ERROR(406, "课程修改失败"),
    STUDENT_GET_ERROR(407, "查询学生失败"),
    STUDENT_UPDATE_ERROR(408, "更新学生信息失败"),
    STUDENT_DELETE_ERROR(409, "删除学生信息失败"),
    STUDENT_ADD_ERROR(410, "添加学生信息失败"),
    PROGRAM_CREATE_ERROR(411, "创建培养方案失败"),
    PROGRAM_GET_ERROR(412, "查询培养方案失败"),
    PROGRAM_DELETE_ERROR(413, "删除培养方案失败"),
    PROGRAM_INSERT_ERROR(414, "向培养方案中添加课程失败"),
    EMPTY_COURSE_NAME_ERROR(415, "课程名不能为空！"),
    PROGRAM_SAVE_ERROR(416, "保存培养方案失败"),
    USER_GET_ERROR(417, "查询用户失败"),
    USER_DELETE_ERROR(418, "删除用户失败"),
    USER_UPDATE_ERROR(419, "修改用户信息失败"),
    USER_ADD_ERROR(420, "添加用户信息失败"),
    LOGIN_NAME_ERROR(421, "不存在该用户"),
    LOGIN_PASSWORD_ERROR(422, "用户名或密码错误"),
    LOGIN_EMPTY_USER(423, "用户为空"),
    REGISTER_REPEAT_ERROR(424, "该用户已存在！");



    private final Integer code;
    private final String message;

    ResultCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
