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

    List<NoteListVO> getTodayNoteFilesList(@Param("userId") long userId,@Param("fileFilter") Integer fileFilter);

    List<NoteListVO> getEarlyNoteFilesList(@Param("userId") long userId,@Param("fileFilter") Integer fileFilter,@Param("startIndex") Integer startIndex);

    List<NoteListVO> getTodayNoteRecordsList(long userId);

    List<NoteListVO> getEarlyNoteRecordsList(@Param("userId") long userId, @Param("startIndex") Integer startIndex);

    int deleteNote(long noteId);

    int deleteNoteFile(long noteId);
}
