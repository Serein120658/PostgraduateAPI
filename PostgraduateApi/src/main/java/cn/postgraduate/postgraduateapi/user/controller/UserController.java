package cn.postgraduate.postgraduateapi.user.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.user.pojo.dto.GetEarlyNoteFileListParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserUploadNoteParam;
import cn.postgraduate.postgraduateapi.user.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import cn.postgraduate.postgraduateapi.user.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("getTodayNoteFilesList")
    @ApiOperation(value = "获取今日笔记文件列表")
    public JsonResult getTodayNoteFilesList(@RequestParam  Integer userId ,@RequestParam Integer fileFilter){
        log.debug("getNoteList" + userId);

        List<NoteListVO> noteList = userService.getTodayNoteFilesList(userId,fileFilter);

        return JsonResult.success(noteList);

    }
    /**
     * 由于昨日笔记很很多，采取一次查10条数据的方式
     */
    @GetMapping("getEarlyNoteFilesList")
    @ApiOperation(value = "获取以往笔记文件列表")
    public JsonResult getEarlyNoteFilesList(GetEarlyNoteFileListParam getEarlyNoteFileListParam){

        List<NoteListVO> noteList = userService.getEarlyNoteFilesList(getEarlyNoteFileListParam);

        return JsonResult.success(noteList);
    }

    @GetMapping("getTodayNoteRecords")
    @ApiOperation(value = "获取今日笔记上传记录")
    public JsonResult getTodayNoteRecords(@RequestParam long userId){
        log.debug("getTodayNoteRecords" + userId);

        List<NoteListVO> noteList = userService.getTodayNoteRecordsList(userId);

        return JsonResult.success(noteList);
    }

    @GetMapping("getEarlyNoteRecords")
    @ApiOperation(value = "获取以往笔记上传记录")
    public JsonResult getEarlyNoteRecords(@RequestParam long userId,@RequestParam Integer pageNum){

        List<NoteListVO> noteList = userService.getEarlyNoteRecordsList(userId,pageNum);

        return JsonResult.success(noteList);
    }

    // 删除笔记，不
    @PostMapping("deleteNote/{noteId}")
    @ApiOperation(value = "删除笔记")
    public JsonResult deleteNote(@PathVariable long noteId){

        log.debug("deleteNote" + noteId);
        userService.deleteNote(noteId);
        return JsonResult.success();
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
