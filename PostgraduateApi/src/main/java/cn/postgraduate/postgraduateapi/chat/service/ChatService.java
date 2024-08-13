package cn.postgraduate.postgraduateapi.chat.service;


import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;

import java.util.List;

public interface ChatService {

    List<UserVO> getFriendList(long userId);
}
