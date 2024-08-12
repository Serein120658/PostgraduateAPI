package cn.postgraduate.postgraduateapi.chat.controller;

import cn.postgraduate.postgraduateapi.chat.mapper.ChatMapper;
import cn.postgraduate.postgraduateapi.chat.pojo.dto.MessageParam;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Api(tags = "聊天模块")
@RequestMapping("/v1/chat/api/")
public class ChatController {

    // 自动装配
    @Autowired
    private ChatMapper chatMapper;

    // 保存聊天,纯文本的
    public void saveTextMessage(long userId,long receivedId,String content) {
        log.debug("保存聊天,纯文本的"+content);
        chatMapper.saveTextMessage(userId, receivedId,content);
    }

    // 保存文件的聊天


    //  这里写入数据库


}
