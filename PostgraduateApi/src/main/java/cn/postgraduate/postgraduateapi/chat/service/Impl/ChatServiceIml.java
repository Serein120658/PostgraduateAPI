package cn.postgraduate.postgraduateapi.chat.service.Impl;

import cn.postgraduate.postgraduateapi.base.exception.ServiceException;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.chat.mapper.ChatMapper;
import cn.postgraduate.postgraduateapi.chat.service.ChatService;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;

@Repository
public class ChatServiceIml implements ChatService {
    @Autowired
    private ChatMapper chatMapper;

    @Override
    public List<UserVO> getFriendList(long userId) {
        List<UserVO> userVOList = chatMapper.getFriendList(userId);
        if(userVOList.isEmpty()){
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }
        return userVOList;
    }
}
