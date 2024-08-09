package cn.postgraduate.postgraduateapi.note.mapper;

import cn.postgraduate.postgraduateapi.note.pojo.entity.FileEntity;
import cn.postgraduate.postgraduateapi.note.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.note.pojo.vo.NoteListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteMapper {
    // 写入笔记记录
    int uploadNote(Note note);

    void uploadFile(FileEntity fileEntity);

    List<NoteListVO> getTodayNoteFilesList(@Param("userId") Integer userId,@Param("fileFilter") Integer fileFilter);

    List<NoteListVO> getEarlyNoteFilesList(@Param("userId") long userId, @Param("fileFilter") Integer fileFilter, @Param("startIndex") Integer startIndex);

    List<NoteListVO> getTodayNoteRecordsList(long userId);

    List<NoteListVO> getEarlyNoteRecordsList(@Param("userId") long userId,@Param("startIndex") Integer startIndex);

    int deleteNote(long noteId);

    int deleteNoteFile(long noteId);
}
