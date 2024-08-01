package cn.postgraduate.postgraduateapi.common.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum StatusCode {

    SUCCESS(200, "成功"),
    PHONE_PASSWORD_ERROR(400, "手机号或密码错误"),
    FAILED(126001, "失败");

    private Integer code;
    private String message;
}
