package cn.postgraduate.postgraduateapi.base.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum StatusCode {

    SUCCESS(1265500, "成功"),
    FAILED(1265501, "失败"),
    PHONE_PASSWORD_ERROR(1265502, "手机号或密码错误"),
    NOT_LOGIN(1265503, "未登录"),
    NOT_NOTE_LIST_FOUND(1265504, "笔记列表未找到"),
    SUCCESS_UPLOAD_NOTE(1265505, "上传笔记成功"),
    ERROR_UPLOAD_NOTE(1265506, "上传笔记失败"),
    NO_MORE_NOTE(1265507, "亲！已经是最后的笔记记录了"),
    // 参数异常状态码
    PARAM_IS_INVALID(1265508, "参数无效"),
    PARAM_IS_BLANK(1265509, "参数为空"),
    PARAM_TYPE_BIND_ERROR(1265510, "参数类型错误"),
    PARAM_NOT_COMPLETE(1265511, "参数缺失"),
    // 用户状态码
    USER_NOT_EXIST(1265512, "用户不存在"),
    USER_HAS_EXIST(1265513, "用户已存在"),
    USER_NOT_LOGIN(1265514, "用户未登录");




    private Integer code;
    private String message;
}
