package cn.postgraduate.postgraduateapi.note.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.note.pojo.dto.UploadNoteParam;
import cn.postgraduate.postgraduateapi.note.service.FileService;
import cn.postgraduate.postgraduateapi.note.service.NoteService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Api(tags = "笔记模块")
@RequestMapping("/v1/notes/api/")
public class NoteController {
    // 自动装配
    @Autowired
    private NoteService noteService;

    // 自动装配文件接口
    @Autowired
    private FileService fileService;

    // 用户上传笔记接口
    @PostMapping("uploadNote")
    @ApiOperation(value = "上传笔记")
    public JsonResult uploadNote(@ModelAttribute UploadNoteParam uploadNoteParam) {
        log.debug("上传笔记参数:" + uploadNoteParam.toString());

        noteService.uploadNote(uploadNoteParam);

        return new JsonResult(StatusCode.SUCCESS_UPLOAD_NOTE);
    }
}
