package cn.postgraduate.postgraduateapi.user.service.impl;

import cn.postgraduate.postgraduateapi.base.exception.ServiceException;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.user.mapper.UserMapper;
import cn.postgraduate.postgraduateapi.user.pojo.dto.GetEarlyNoteListParam;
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
    public List<NoteListVO> getTodayNoteList(long userId){

        log.debug("获取今日笔记业务逻辑：userId", userId);
        List<NoteListVO> noteList = userMapper.getTodayNoteList(userId);
        if (noteList.isEmpty()){
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }

        return noteList;
    }


    @Override
    public List<NoteListVO> getEarlyNoteList(GetEarlyNoteListParam getEarlyNoteListParam){
        log.debug("获取以往笔记业务逻辑：getEarlyNoteListParam", getEarlyNoteListParam);

        long userId = getEarlyNoteListParam.getUserId();
        Integer imageFilter = getEarlyNoteListParam.getImageFilter();
        // 如果没有传入要获取的数据类型，则默认获取全部数据  1 则为图片类型
        if(imageFilter == null){
            imageFilter = 1;
        }


        // 计算起始页码
        int pageNum = getEarlyNoteListParam.getPageNum();
        Integer startIndex = (pageNum - 1) * 10;


        List<NoteListVO> noteList = userMapper.getEarlyNoteList(userId, imageFilter, startIndex);
        if (noteList.isEmpty()){
            throw new ServiceException(StatusCode.NOT_NOTE_LIST_FOUND);
        }
        // 当获取到的数据一次小于10条的时候，说明已经没有数据了
        // 此时要告诉用户，已经没有数据了
//        log.debug("获取以往笔记业务逻辑：", noteList.size());
//        if (noteList.size() < 10){
//            throw new ServiceException(StatusCode.NO_MORE_NOTE);
//        }
        return noteList;
    }
}
