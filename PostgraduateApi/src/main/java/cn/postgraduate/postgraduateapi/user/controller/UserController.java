package cn.postgraduate.postgraduateapi.user.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.user.pojo.dto.GetEarlyNoteListParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserUploadNoteParam;
import cn.postgraduate.postgraduateapi.user.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.user.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import cn.postgraduate.postgraduateapi.user.service.UserService;
import cn.postgraduate.postgraduateapi.user.utils.FileServices;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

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

    @PostMapping("uploadNote")
    @ApiOperation(value = "上传笔记")
    public JsonResult uploadNote(@ModelAttribute UserUploadNoteParam userUploadNoteParam){

        log.debug("uploadNote" + userUploadNoteParam.toString());

        userService.uploadNote(userUploadNoteParam);

        return new JsonResult(StatusCode.SUCCESS_UPLOAD_NOTE);
    }

    @GetMapping("getTodayNoteList")
    @ApiOperation(value = "获取今日笔记列表")
    public JsonResult getTodayNoteList(@RequestParam  Integer userId){
        log.debug("getNoteList" + userId);

        List<NoteListVO> noteList = userService.getTodayNoteList(userId);

        return JsonResult.success(noteList);

    }
    /**
     * 由于昨日笔记很很多，采取一次查10条数据的方式
     */
    @GetMapping("getEarlyNoteList")
    @ApiOperation(value = "获取以往笔记列表")
    public JsonResult getEarlyNoteList(GetEarlyNoteListParam getEarlyNoteListParam){

        List<NoteListVO> noteList = userService.getEarlyNoteList(getEarlyNoteListParam);

        return JsonResult.success(noteList);
    }





}
