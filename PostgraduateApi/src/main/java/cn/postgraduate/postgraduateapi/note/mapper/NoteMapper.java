package cn.postgraduate.postgraduateapi.note.mapper;

import cn.postgraduate.postgraduateapi.note.pojo.entity.FileEntity;
import cn.postgraduate.postgraduateapi.note.pojo.entity.Note;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteMapper {
    // 写入笔记记录
    int uploadNote(Note note);

    void uploadFile(FileEntity fileEntity);
}
