package cn.postgraduate.postgraduateapi.user.mapper;

import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginDTO;
import cn.postgraduate.postgraduateapi.user.pojo.entity.File;
import cn.postgraduate.postgraduateapi.user.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.user.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;

import java.util.List;


public interface UserMapper {

    UserVO login(UserLoginDTO userLoginDTO);

    int uploadNote(Note note);

    int uploadFile(File file);

    List<NoteListVO> getTodayNoteList(long userId);
}
