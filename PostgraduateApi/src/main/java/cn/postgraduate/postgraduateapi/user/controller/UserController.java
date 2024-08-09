package cn.postgraduate.postgraduateapi.user.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import cn.postgraduate.postgraduateapi.user.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * controller层的作用就是接收请求，调用service层，将结果返回给前端
 * 对于大量的接口，可以减少代码臃肿，减少代码重复
 */

@Slf4j
@Api(tags = "用户模块")
@RestController
@RequestMapping("/v1/users/api/")
public class UserController {

    // 自动装配
    @Autowired
    private UserService userService;


    @PostMapping("login")
    @ApiOperation(value = "用户登录")
    public JsonResult login(@RequestBody UserLoginParam userLoginParam) {
        log.debug("login" + userLoginParam.toString());
        UserVO userVO = userService.login(userLoginParam);
        return JsonResult.success(userVO);
    }








//    @GetMapping("getEarlyNoteRecords")
//    @ApiOperation(value = "获取以往笔记上传记录")
//    public JsonResult getEarlyNoteAll(GetEarlyNoteFileListParam getEarlyNoteFileListParam){
//
//        List<NoteListVO> noteList = userService.getEarlyNoteAll(getEarlyNoteFileListParam);
//
//        return JsonResult.success(noteList);
//    }




}
