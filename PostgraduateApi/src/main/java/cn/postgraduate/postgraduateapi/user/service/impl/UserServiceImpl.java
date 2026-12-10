package cn.postgraduate.postgraduateapi.user.service.impl;

import cn.postgraduate.postgraduateapi.base.exception.ServiceException;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.user.mapper.UserMapper;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import cn.postgraduate.postgraduateapi.user.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    // 自动装配
    @Autowired
    private UserMapper userMapper;

    @Override
    public UserVO login(UserLoginParam userLoginParam) {
        log.debug("用户登录业务逻辑：userLoginParam={}", userLoginParam);

        var userVO = userMapper.login(userLoginParam);
        if (userVO == null) {
            throw new ServiceException(StatusCode.PHONE_PASSWORD_ERROR);
        }
        return userVO;
    }

}
