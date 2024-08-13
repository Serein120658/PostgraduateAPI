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
import org.springframework.web.multipart.MultipartFile;


import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    private NoteMapper noteMapper;

    @Autowired
    private FileService fileService;

    // 上传文件
    @Override
    public void uploadNote(UploadNoteParam uploadNoteParam){
        log.debug("uploadNoteParam:{}",uploadNoteParam);
        // 笔记实体类
        Note note = new Note();
        BeanUtils.copyProperties(uploadNoteParam, note);
        note.setUserId(uploadNoteParam.getUserId());
        note.setCreatedTime(new Date());
        note.setUpdatedAt(new Date());

        int result = noteMapper.uploadNote(note);
        if (result == 0){
            throw new ServiceException(StatusCode.FAILED);
        }

        // 获取自增的note表中的id
        long noteId = note.getId();
        List<MultipartFile> fileList = uploadNoteParam.getFileList();
        // 遍历数组
//        log.debug("fileList:{}",fileList);
        for (MultipartFile file : fileList){
            fileService.saveFile(file, noteId);
        }

    }

    // 获取今日笔记文件列表
    @Override
    public List<NoteListVO> getTodayNoteFilesList(Integer userId, Integer fileFilter) {

        log.debug("userId:{},fileFilter:{}",userId,fileFilter);

        List<NoteListVO> noteList = noteMapper.getTodayNoteFilesList(userId,fileFilter);
        if (noteList.isEmpty()){
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }

        return noteList;
    }

    // 获取以往笔记文件列表

    @Override
    public List<NoteListVO> getEarlyNoteFilesList(GetEarlyNoteFileListParam getEarlyNoteFileListParam) {

        log.debug("getEarlyNoteFileListParam:{}",getEarlyNoteFileListParam);
        // 获取参数
        long userId = getEarlyNoteFileListParam.getUserId();
        Integer fileFilter = getEarlyNoteFileListParam.getFileFilter();

        if(fileFilter == null){
            fileFilter = 1;
        }

        // 根据页码计算起始
        Integer pageNum = getEarlyNoteFileListParam.getPageNum();
        if (pageNum == null){
            pageNum = 1;
        }
        Integer startIndex = (pageNum - 1) * 10;

        List<NoteListVO> noteList = noteMapper.getEarlyNoteFilesList(userId,fileFilter,startIndex);
        if (noteList.isEmpty()){
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }

        return noteList;
    }

        // 获取今日笔记记录
    @Override
    public List<NoteListVO> getTodayNoteRecordsList(long userId){
        log.debug("获取今日笔记记录业务逻辑：userId", userId);
        return noteMapper.getTodayNoteRecordsList(userId);
    }

    @Override
    public List<NoteListVO> getEarlyNoteRecordsList(long userId,Integer pageNum){
        log.debug("获取以往笔记记录业务逻辑：userId", userId + "pageNum", pageNum);
        if (pageNum == null){
            pageNum = 1;
        }
        // 计算起始页码
        Integer startIndex = (pageNum - 1) * 6;

        return noteMapper.getEarlyNoteRecordsList(userId, startIndex);
    }

    // 删除笔记
    @Override
    public void deleteNote(long noteId){
        log.debug("删除笔记业务逻辑：noteId", noteId);
        int resultNote = noteMapper.deleteNote(noteId);
        int resultFile = noteMapper.deleteNoteFile(noteId);
        if (resultNote == 0 || resultFile == 0){
            throw new ServiceException(StatusCode.FAILED);
        }

    }
}
