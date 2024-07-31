package cn.postgraduate.postgraduateapi.controller;

import cn.postgraduate.postgraduateapi.common.response.JsonResult;
import cn.postgraduate.postgraduateapi.common.response.StatusCode;
import cn.postgraduate.postgraduateapi.pojo.dto.UserLoginDTO;
import cn.postgraduate.postgraduateapi.pojo.mapper.UserMapper;
import cn.postgraduate.postgraduateapi.pojo.vo.UserVO;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Api(tags = "用户模块")
@RestController
@RequestMapping("/v1/users/")
public class UserController {

    // 自动装配
    @Autowired
    private UserMapper userMapper;

    @PostMapping("login")
    public JsonResult login(@RequestBody UserLoginDTO userLoginDTO) {

        log.debug("login" + userLoginDTO.toString());

        UserVO userVO = userMapper.login(userLoginDTO);
        if (userVO == null) {
            return new JsonResult(StatusCode.PHONE_PASSWORD_ERROR);
        }
        return JsonResult.success(userVO);
    }
}
