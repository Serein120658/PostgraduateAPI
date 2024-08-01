package cn.postgraduate.postgraduateapi.mapper;

import cn.postgraduate.postgraduateapi.pojo.dto.UserLoginDTO;
import cn.postgraduate.postgraduateapi.pojo.vo.UserVO;

public interface UserMapper {

    UserVO login(UserLoginDTO userLoginDTO);
}
