package cn.postgraduate.postgraduateapi.base.response;

public record JsonResult(Integer code, String message, Object data) {

    public JsonResult(StatusCode statusCode, Object data) {
        this(statusCode.getCode(), statusCode.getMessage(), data);
    }

    public JsonResult(StatusCode statusCode) {
        this(statusCode, null);
    }

    // 成功的静态方法
    public static JsonResult success(Object data) {
        return new JsonResult(StatusCode.SUCCESS, data);
    }

    public static JsonResult success() {
        return success(null);
    }
}
