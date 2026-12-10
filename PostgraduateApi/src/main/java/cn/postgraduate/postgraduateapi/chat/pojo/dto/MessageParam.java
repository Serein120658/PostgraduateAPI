package cn.postgraduate.postgraduateapi.chat.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 用于获取消息的参数
 */
public record MessageParam(
        @Schema(description = "接收者id")
        long receiverId,

        @Schema(description = "消息内容") // 纯文本
        String content
) {
}
