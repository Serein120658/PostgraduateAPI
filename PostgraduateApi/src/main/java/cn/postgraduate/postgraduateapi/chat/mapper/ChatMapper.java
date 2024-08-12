package cn.postgraduate.postgraduateapi.chat.mapper;

import cn.postgraduate.postgraduateapi.chat.pojo.dto.MessageParam;

public interface ChatMapper {
    void saveTextMessage(long userId,long receivedId,String content);
}
