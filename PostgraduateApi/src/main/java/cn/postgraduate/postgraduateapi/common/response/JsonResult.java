package cn.postgraduate.postgraduateapi.common.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class JsonResult {
    private Integer code;
    private String message;
    private Object data;

    public JsonResult(StatusCode statusCode, Object data){
        this.code = statusCode.getCode();
        this.message = statusCode.getMessage();
        this.data = data;
    }

    public JsonResult(StatusCode statusCode){
        this.code = statusCode.getCode();
        this.message = statusCode.getMessage();
    }

    // 成功的静态方法
    public static JsonResult success(Object data){
        return new JsonResult(StatusCode.SUCCESS , data);
    }

    public static JsonResult success(){
        return success(null);
    }
}
