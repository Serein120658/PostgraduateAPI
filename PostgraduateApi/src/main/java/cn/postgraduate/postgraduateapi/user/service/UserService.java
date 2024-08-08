package cn.postgraduate.postgraduateapi.user.service;

import cn.postgraduate.postgraduateapi.user.pojo.dto.GetEarlyNoteFileListParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserUploadNoteParam;
import cn.postgraduate.postgraduateapi.user.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;

import java.util.List;

public interface UserService  {

    UserVO login(UserLoginParam userLoginParam);

    int uploadNote(UserUploadNoteParam userUploadNoteParam);

    List<NoteListVO> getTodayNoteFilesList(long userId, Integer fileFilter);

    List<NoteListVO> getEarlyNoteFilesList(GetEarlyNoteFileListParam getEarlyNoteFileListParam);

    List<NoteListVO> getTodayNoteRecordsList(long userId);

    List<NoteListVO> getEarlyNoteRecordsList(long userId, Integer pageNum);

    void deleteNote(long noteId);
}
