package cn.postgraduate.postgraduateapi.user.service;

import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;

public interface UserService  {

    UserVO login(UserLoginParam userLoginParam);

}
