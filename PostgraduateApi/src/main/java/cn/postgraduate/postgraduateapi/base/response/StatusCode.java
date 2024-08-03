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
    NO_MORE_NOTE(1265506, "亲！已经是最后的笔记记录了");



    private Integer code;
    private String message;
}
