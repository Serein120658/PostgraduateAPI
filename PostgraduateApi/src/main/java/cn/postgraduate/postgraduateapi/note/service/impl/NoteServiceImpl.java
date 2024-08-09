package cn.postgraduate.postgraduateapi.note.service.impl;

import cn.postgraduate.postgraduateapi.base.exception.ServiceException;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.note.mapper.NoteMapper;
import cn.postgraduate.postgraduateapi.note.pojo.dto.UploadNoteParam;
import cn.postgraduate.postgraduateapi.note.pojo.entity.Note;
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
        log.debug("fileList:{}",fileList);
        for (MultipartFile file : fileList){
            fileService.saveFile(file, noteId);
        }

    }
}
