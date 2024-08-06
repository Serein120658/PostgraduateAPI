package cn.postgraduate.postgraduateapi.user.service;

import cn.postgraduate.postgraduateapi.user.pojo.dto.GetEarlyNoteListParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.dto.UserUploadNoteParam;
import cn.postgraduate.postgraduateapi.user.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserService  {

    UserVO login(UserLoginParam userLoginParam);

    int uploadNote(UserUploadNoteParam userUploadNoteParam);

    List<NoteListVO> getTodayNoteList(long userId);

    List<NoteListVO> getEarlyNoteList(GetEarlyNoteListParam getEarlyNoteListParam);
}
