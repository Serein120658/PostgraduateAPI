package cn.postgraduate.postgraduateapi.chat.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用于获取消息的参数
 */
@Data
public class MessageParam {

    @ApiModelProperty(value = "接收者id")
    private long receiverId;

    @ApiModelProperty(value = "消息内容")  // 纯文本
    private String content;

}
