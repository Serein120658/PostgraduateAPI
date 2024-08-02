package cn.postgraduate.postgraduateapi.user.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginDTO;
import cn.postgraduate.postgraduateapi.user.mapper.UserMapper;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserUploadNoteDTO;
import cn.postgraduate.postgraduateapi.user.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.user.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import cn.postgraduate.postgraduateapi.user.utils.FileServices;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@Slf4j
@Api(tags = "用户模块")
@RestController
@RequestMapping("/v1/users/api/")
public class UserController {

    // 自动装配
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private FileServices fileService;

    @PostMapping("login")
    @ApiOperation(value = "用户登录")
    public JsonResult login(@RequestBody UserLoginDTO userLoginDTO) {

        log.debug("login" + userLoginDTO.toString());

        UserVO userVO = userMapper.login(userLoginDTO);
        if (userVO == null) {
            return new JsonResult(StatusCode.PHONE_PASSWORD_ERROR);
        }
        return JsonResult.success(userVO);
    }

    /**
     * 上传笔记
     * 思路  将文件基本信息写入数据库
     *      先将基本的
     *  使用字节流读取文件并写入指定文件夹下
     * @param userUploadNoteDTO
     * @return
     */

    @PostMapping("uploadNote")
    @ApiOperation(value = "上传笔记")
    public JsonResult uploadNote(@ModelAttribute UserUploadNoteDTO userUploadNoteDTO){

        log.debug("uploadNote" + userUploadNoteDTO.toString());
        try {
            log.debug("用户ID: " + userUploadNoteDTO.getUserId());
            log.debug("标题: " + userUploadNoteDTO.getTitle());
            log.debug("描述: " + userUploadNoteDTO.getDescription());
            // 上面的数据插入到note表
            Note note = new Note();
            note.setTitle(userUploadNoteDTO.getTitle());
            note.setDescription(userUploadNoteDTO.getDescription());
            note.setUserId(userUploadNoteDTO.getUserId());
            note.setCreatedTime(new Date());
            note.setUpdatedAt(new Date());

            // 向note表中插入数据
            int result = userMapper.uploadNote(note);
            if (result == 0) {
                return new JsonResult(StatusCode.FAILED);
            }

            // 获取自增的id
            long noteId = note.getId();

            List<MultipartFile> files = userUploadNoteDTO.getFileList();
            for (MultipartFile file : files) {
                fileService.saveFile(file, noteId);
            }




            // 处理笔记上传逻辑
            // ...

        } catch (Exception e) {
            log.error("笔记上传失败", e);
        }

        return JsonResult.success();
    }

    @GetMapping("getTodayNoteList")
    @ApiOperation(value = "获取笔记列表")
    public JsonResult getTodayNoteList(@RequestParam  Integer userId){
        log.debug("getNoteList" + userId);

        List<NoteListVO> noteList = userMapper.getTodayNoteList(userId);

        return JsonResult.success(noteList);

    }
}
