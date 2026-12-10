package cn.postgraduate.postgraduateapi.base.exception;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /*
    登录业务逻辑层异常
     */
    @ExceptionHandler(ServiceException.class)
    public JsonResult doHandleServiceException(ServiceException ex) {
        log.error("ServiceException: {}", ex.getStatusCode().getMessage());
        return new JsonResult(ex.getStatusCode());
    }
}
