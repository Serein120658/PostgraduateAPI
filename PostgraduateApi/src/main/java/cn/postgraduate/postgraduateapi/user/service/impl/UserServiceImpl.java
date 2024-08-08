package cn.postgraduate.postgraduateapi.user.service.impl;

import cn.postgraduate.postgraduateapi.base.exception.ServiceException;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.user.mapper.UserMapper;
import cn.postgraduate.postgraduateapi.user.pojo.dto.GetEarlyNoteFileListParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserUploadNoteParam;
import cn.postgraduate.postgraduateapi.user.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.user.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import cn.postgraduate.postgraduateapi.user.service.UserService;
import cn.postgraduate.postgraduateapi.user.utils.FileServices;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    // 自动装配
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private FileServices fileService;

    @Override
    public UserVO login(UserLoginParam userLoginParam) {
        log.debug("用户登录业务逻辑：userLoginParam", userLoginParam);

        UserVO userVO = userMapper.login(userLoginParam);
        if (userVO == null){
            throw new ServiceException(StatusCode.PHONE_PASSWORD_ERROR);
        }
        return userVO;
    }

    @Override
    public int uploadNote(UserUploadNoteParam userUploadNoteParam){
        log.debug("上传笔记业务逻辑：userUploadNoteParam", userUploadNoteParam);

        Note note = new Note();
        BeanUtils.copyProperties(userUploadNoteParam, note);
        note.setUserId(userUploadNoteParam.getUserId());
        note.setCreatedTime(new Date());
        note.setUpdatedAt(new Date());

        int result = userMapper.uploadNote(note);
        if (result == 0){
            throw new ServiceException(StatusCode.FAILED);
        }

        // 获取自增的note表的id
        long noteId = note.getId();
        List<MultipartFile> files = userUploadNoteParam.getFileList();
        for (MultipartFile file : files) {
            fileService.saveFile(file, noteId);
        }
        return result;
    }

    @Override
    public List<NoteListVO> getTodayNoteFilesList(long userId,Integer fileFilter){

        log.debug("获取今日笔记业务逻辑：用户id"+ userId + "想要的文件类型id：" + fileFilter);

        List<NoteListVO> noteList = userMapper.getTodayNoteFilesList(userId, fileFilter);
        if (noteList.isEmpty()){
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }

        return noteList;
    }


    @Override
    public List<NoteListVO> getEarlyNoteFilesList(GetEarlyNoteFileListParam getEarlyNoteFileListParam){
        log.debug("获取以往笔记业务逻辑：getEarlyNoteListParam", getEarlyNoteFileListParam);

        long userId = getEarlyNoteFileListParam.getUserId();
        Integer fileFilter = getEarlyNoteFileListParam.getFileFilter();
        // 如果没有传入要获取的数据类型，则默认获取全部数据  1 则为图片类型
        if(fileFilter == null){
            fileFilter = 1;
        }


        // 计算起始页码
        int pageNum = getEarlyNoteFileListParam.getPageNum();
        Integer startIndex = (pageNum - 1) * 10;


        List<NoteListVO> noteList = userMapper.getEarlyNoteFilesList(userId, fileFilter, startIndex);
        if (noteList.isEmpty()){
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }
        // 当获取到的数据一次小于10条的时候，说明已经没有数据了

        return noteList;
    }


    // 获取今日笔记记录
    @Override
    public List<NoteListVO> getTodayNoteRecordsList(long userId){
        log.debug("获取今日笔记记录业务逻辑：userId", userId);
        return userMapper.getTodayNoteRecordsList(userId);
    }

    @Override
    public List<NoteListVO> getEarlyNoteRecordsList(long userId,Integer pageNum){
        log.debug("获取以往笔记记录业务逻辑：userId", userId + "pageNum", pageNum);
        if (pageNum == null){
            pageNum = 1;
        }
        // 计算起始页码
        Integer startIndex = (pageNum - 1) * 6;

        return userMapper.getEarlyNoteRecordsList(userId, startIndex);
    }

    // 删除笔记
    @Override
    public void deleteNote(long noteId){
        log.debug("删除笔记业务逻辑：noteId", noteId);
        int resultNote = userMapper.deleteNote(noteId);
        int resultFile = userMapper.deleteNoteFile(noteId);
        if (resultNote == 0 || resultFile == 0){
            throw new ServiceException(StatusCode.FAILED);
        }

    }

}
