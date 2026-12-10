package cn.postgraduate.postgraduateapi.chat.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.chat.service.ChatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Tag(name = "聊天模块")
@RequestMapping("/v1/chat/api")
public class ChatController {
    @Autowired
    private ChatService chatService;

    // 获取好友列表
    @GetMapping("/getFriendList")
    @Operation(summary = "获取好友列表")
    public JsonResult getFriendList(@RequestParam("userId") long userId) {
        log.debug("获取好友列表: {}", userId);

        var friendList = chatService.getFriendList(userId);

        return JsonResult.success(friendList);
    }
}
