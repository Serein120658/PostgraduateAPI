package cn.postgraduate.postgraduateapi.common.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum StatusCode {

    SUCCESS(200, "成功");

    private Integer code;
    private String message;
}
