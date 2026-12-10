package cn.postgraduate.postgraduateapi.note.service.impl;

import cn.postgraduate.postgraduateapi.base.exception.ServiceException;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.note.mapper.NoteMapper;
import cn.postgraduate.postgraduateapi.note.pojo.dto.GetEarlyNoteFileListParam;
import cn.postgraduate.postgraduateapi.note.pojo.dto.UploadNoteParam;
import cn.postgraduate.postgraduateapi.note.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.note.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.note.service.FileService;
import cn.postgraduate.postgraduateapi.note.service.NoteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    private NoteMapper noteMapper;

    @Autowired
    private FileService fileService;

    // 上传文件
    @Override
    public void uploadNote(UploadNoteParam uploadNoteParam) {
        log.debug("uploadNoteParam:{}", uploadNoteParam);
        // 笔记实体类
        var note = new Note();
        BeanUtils.copyProperties(uploadNoteParam, note);
        var now = LocalDateTime.now();
        note.setUserId(uploadNoteParam.getUserId());
        note.setCreatedTime(now);
        note.setUpdatedAt(now);

        var result = noteMapper.uploadNote(note);
        if (result == 0) {
            throw new ServiceException(StatusCode.FAILED);
        }

        // 获取自增的note表中的id
        long noteId = note.getId();
        var fileList = Optional.ofNullable(uploadNoteParam.getFileList()).orElse(List.of());
        // 遍历数组
        for (var file : fileList) {
            fileService.saveFile(file, noteId);
        }
    }

    // 获取今日笔记文件列表
    @Override
    public List<NoteListVO> getTodayNoteFilesList(Integer userId, Integer fileFilter) {
        log.debug("userId:{},fileFilter:{}", userId, fileFilter);

        var noteList = noteMapper.getTodayNoteFilesList(userId, fileFilter);
        if (noteList.isEmpty()) {
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }

        return noteList;
    }

    // 获取以往笔记文件列表
    @Override
    public List<NoteListVO> getEarlyNoteFilesList(GetEarlyNoteFileListParam getEarlyNoteFileListParam) {
        log.debug("getEarlyNoteFileListParam:{}", getEarlyNoteFileListParam);
        // 获取参数
        if (getEarlyNoteFileListParam.getUserId() == null) {
            throw new ServiceException(StatusCode.PARAM_NOT_COMPLETE);
        }
        long userId = getEarlyNoteFileListParam.getUserId();
        var fileFilter = Objects.requireNonNullElse(getEarlyNoteFileListParam.getFileFilter(), 1);

        // 根据页码计算起始
        var pageNum = Objects.requireNonNullElse(getEarlyNoteFileListParam.getPageNum(), 1);
        var startIndex = (pageNum - 1) * 10;

        var noteList = noteMapper.getEarlyNoteFilesList(userId, fileFilter, startIndex);
        if (noteList.isEmpty()) {
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }

        return noteList;
    }

    // 获取今日笔记记录
    @Override
    public List<NoteListVO> getTodayNoteRecordsList(long userId) {
        log.debug("获取今日笔记记录业务逻辑：userId={}", userId);
        return noteMapper.getTodayNoteRecordsList(userId);
    }

    @Override
    public List<NoteListVO> getEarlyNoteRecordsList(long userId, Integer pageNum) {
        log.debug("获取以往笔记记录业务逻辑：userId={}, pageNum={}", userId, pageNum);
        var currentPage = Objects.requireNonNullElse(pageNum, 1);
        // 计算起始页码
        var startIndex = (currentPage - 1) * 6;

        return noteMapper.getEarlyNoteRecordsList(userId, startIndex);
    }

    // 删除笔记
    @Override
    public void deleteNote(long noteId) {
        log.debug("删除笔记业务逻辑：noteId={}", noteId);
        var resultNote = noteMapper.deleteNote(noteId);
        var resultFile = noteMapper.deleteNoteFile(noteId);
        if (resultNote == 0 || resultFile == 0) {
            throw new ServiceException(StatusCode.FAILED);
        }
    }
}
