package cn.postgraduate.postgraduateapi.chat.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.chat.mapper.ChatMapper;
import cn.postgraduate.postgraduateapi.chat.pojo.dto.MessageParam;
import cn.postgraduate.postgraduateapi.chat.service.ChatService;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@Api(tags = "聊天模块")
@RequestMapping("/v1/chat/api")
public class ChatController {
    @Autowired
    private ChatService chatService;

    // 获取好友列表
    @GetMapping("/getFriendList")
    public JsonResult getFriendList(long userId) {
        log.debug("获取好友列表" + userId);

        List<UserVO> friendList = chatService.getFriendList(userId);

        return JsonResult.success(friendList);

    }
}
