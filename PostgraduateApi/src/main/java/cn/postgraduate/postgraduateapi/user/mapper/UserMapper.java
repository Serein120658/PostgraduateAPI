package cn.postgraduate.postgraduateapi.user.mapper;

import cn.postgraduate.postgraduateapi.user.pojo.dto.UserLoginParam;
import cn.postgraduate.postgraduateapi.user.pojo.entity.File;
import cn.postgraduate.postgraduateapi.user.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.user.pojo.vo.NoteListVO;
import cn.postgraduate.postgraduateapi.user.pojo.vo.UserVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface UserMapper {

    UserVO login(UserLoginParam userLoginParam);

    int uploadNote(Note note);

    int uploadFile(File file);

    List<NoteListVO> getTodayNoteList(long userId);

    List<NoteListVO> getEarlyNoteList(@Param("userId") long userId,@Param("imageFilter") Integer imageFilter,@Param("pageNum") Integer pageNum);
}
