package cn.postgraduate.postgraduateapi.pojo.mapper;

import cn.postgraduate.postgraduateapi.pojo.dto.UserLoginDTO;
import cn.postgraduate.postgraduateapi.pojo.vo.UserVO;

public interface UserMapper {

    UserVO login(UserLoginDTO userLoginDTO);
}
