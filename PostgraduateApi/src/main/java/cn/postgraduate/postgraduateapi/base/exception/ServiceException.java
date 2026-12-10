package cn.postgraduate.postgraduateapi.base.exception;

import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import lombok.Getter;

/**
 * 自定义业务异常类
 */
@Getter
public class ServiceException extends RuntimeException {

    private final StatusCode statusCode;

    public ServiceException(StatusCode statusCode) {
        super(statusCode.getMessage());
        this.statusCode = statusCode;
    }
}
