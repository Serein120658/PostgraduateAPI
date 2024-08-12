package cn.postgraduate.postgraduateapi.chat.service.Impl;

import cn.postgraduate.postgraduateapi.chat.controller.ChatController;
import cn.postgraduate.postgraduateapi.chat.pojo.dto.MessageParam;
import cn.postgraduate.postgraduateapi.chat.service.WebSocketSingleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.ByteBuffer;

@Slf4j
@Service
public class WebSocketSingleServiceImpl implements WebSocketSingleService {

    // 自动装配
    @Autowired
    private ChatController chatController;

}
