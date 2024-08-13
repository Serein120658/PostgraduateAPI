package cn.postgraduate.postgraduateapi.chat.mapper;

import cn.postgraduate.postgraduateapi.chat.pojo.dto.MessageParam;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;

import java.util.List;

public interface ChatMapper {

    List<UserVO> getFriendList(long userId);
}
