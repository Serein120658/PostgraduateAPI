package cn.postgraduate.postgraduateapi.note.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.note.pojo.dto.GetEarlyNoteFileListParam;
import cn.postgraduate.postgraduateapi.note.pojo.dto.UploadNoteParam;
import cn.postgraduate.postgraduateapi.note.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.note.service.NoteService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@Api(tags = "笔记模块")
@RequestMapping("/v1/notes/api/")
public class NoteController {
    // 自动装配
    @Autowired
    private NoteService noteService;

    // 用户上传笔记接口
    @PostMapping("uploadNote")
    @ApiOperation(value = "上传笔记")
    public JsonResult uploadNote(@ModelAttribute UploadNoteParam uploadNoteParam) {
        log.debug("上传笔记参数:" + uploadNoteParam.toString());

        noteService.uploadNote(uploadNoteParam);

        return new JsonResult(StatusCode.SUCCESS_UPLOAD_NOTE);
    }

    // 获取今日笔记文件列表
    @GetMapping("getTodayNoteFilesList")
    @ApiOperation(value = "获取今日笔记文件列表")
    public JsonResult getTodayNoteFilesList(@RequestParam  Integer userId ,@RequestParam Integer fileFilter) {
        log.debug("获取今日笔记文件列表参数:" + userId + " " + fileFilter);

        List<NoteListVO> noteListVOList = noteService.getTodayNoteFilesList(userId,fileFilter);

        return JsonResult.success(noteListVOList);
    }

    // 获取以往笔记文件列表
    @GetMapping("getEarlyNoteFilesList")
    @ApiOperation(value = "获取以往笔记文件列表")
    public JsonResult getEarlyNoteFilesList(GetEarlyNoteFileListParam getEarlyNoteFileListParam) {
        log.debug("获取以往笔记文件列表参数:" + getEarlyNoteFileListParam.toString());

        List<NoteListVO> noteList = noteService.getEarlyNoteFilesList(getEarlyNoteFileListParam);

        return JsonResult.success(noteList);
    }

    @GetMapping("getTodayNoteRecords")
    @ApiOperation(value = "获取今日笔记上传记录")
    public JsonResult getTodayNoteRecords(@RequestParam long userId){
        log.debug("getTodayNoteRecords" + userId);

        List<NoteListVO> noteList = noteService.getTodayNoteRecordsList(userId);

        return JsonResult.success(noteList);
    }

    @GetMapping("getEarlyNoteRecords")
    @ApiOperation(value = "获取以往笔记上传记录")
    public JsonResult getEarlyNoteRecords(@RequestParam long userId,@RequestParam Integer pageNum){

        List<NoteListVO> noteList = noteService.getEarlyNoteRecordsList(userId,pageNum);

        return JsonResult.success(noteList);
    }

    // 删除笔记，不
    @PostMapping("deleteNote/{noteId}")
    @ApiOperation(value = "删除笔记")
    public JsonResult deleteNote(@PathVariable long noteId){

        log.debug("deleteNote" + noteId);
        noteService.deleteNote(noteId);
        return JsonResult.success();
    }

}
