package cn.postgraduate.postgraduateapi.user.mapper;

import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface UserMapper {

    UserVO login(UserLoginParam userLoginParam);

}
