package cn.postgraduate.postgraduateapi.note.controller;

import cn.postgraduate.postgraduateapi.base.response.JsonResult;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.note.pojo.dto.GetEarlyNoteFileListParam;
import cn.postgraduate.postgraduateapi.note.pojo.dto.UploadNoteParam;
import cn.postgraduate.postgraduateapi.note.service.NoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@Tag(name = "笔记模块")
@RequestMapping("/v1/notes/api/")
public class NoteController {
    // 自动装配
    @Autowired
    private NoteService noteService;

    // 用户上传笔记接口
    @PostMapping("uploadNote")
    @Operation(summary = "上传笔记")
    public JsonResult uploadNote(@ModelAttribute UploadNoteParam uploadNoteParam) {
        log.debug("上传笔记参数: {}", uploadNoteParam);

        noteService.uploadNote(uploadNoteParam);

        return new JsonResult(StatusCode.SUCCESS_UPLOAD_NOTE);
    }

    // 获取今日笔记文件列表
    @GetMapping("getTodayNoteFilesList")
    @Operation(summary = "获取今日笔记文件列表")
    public JsonResult getTodayNoteFilesList(@RequestParam("userId") Integer userId,
                                            @RequestParam("fileFilter") Integer fileFilter) {
        log.debug("获取今日笔记文件列表参数: userId={}, fileFilter={}", userId, fileFilter);

        var noteListVOList = noteService.getTodayNoteFilesList(userId, fileFilter);

        return JsonResult.success(noteListVOList);
    }

    // 获取以往笔记文件列表
    @GetMapping("getEarlyNoteFilesList")
    @Operation(summary = "获取以往笔记文件列表")
    public JsonResult getEarlyNoteFilesList(GetEarlyNoteFileListParam getEarlyNoteFileListParam) {
        log.debug("获取以往笔记文件列表参数: {}", getEarlyNoteFileListParam);

        var noteList = noteService.getEarlyNoteFilesList(getEarlyNoteFileListParam);

        return JsonResult.success(noteList);
    }

    @GetMapping("getTodayNoteRecords")
    @Operation(summary = "获取今日笔记上传记录")
    public JsonResult getTodayNoteRecords(@RequestParam("userId") long userId) {
        log.debug("getTodayNoteRecords: {}", userId);

        var noteList = noteService.getTodayNoteRecordsList(userId);

        return JsonResult.success(noteList);
    }

    @GetMapping("getEarlyNoteRecords")
    @Operation(summary = "获取以往笔记上传记录")
    public JsonResult getEarlyNoteRecords(@RequestParam("userId") long userId,
                                          @RequestParam("pageNum") Integer pageNum) {
        var noteList = noteService.getEarlyNoteRecordsList(userId, pageNum);

        return JsonResult.success(noteList);
    }

    // 删除笔记，不
    @PostMapping("deleteNote/{noteId}")
    @Operation(summary = "删除笔记")
    public JsonResult deleteNote(@PathVariable("noteId") long noteId) {
        log.debug("deleteNote: {}", noteId);
        noteService.deleteNote(noteId);
        return JsonResult.success();
    }

}
