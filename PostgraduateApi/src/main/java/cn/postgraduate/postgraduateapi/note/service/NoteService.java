package cn.postgraduate.postgraduateapi.note.service;


import cn.postgraduate.postgraduateapi.note.pojo.dto.GetEarlyNoteFileListParam;
import cn.postgraduate.postgraduateapi.note.pojo.dto.UploadNoteParam;
import cn.postgraduate.postgraduateapi.note.pojo.vo.NoteListVO;

import java.util.List;

public interface NoteService {
    void uploadNote(UploadNoteParam uploadNoteParam);

    List<NoteListVO> getTodayNoteFilesList(Integer userId, Integer fileFilter);

    List<NoteListVO> getEarlyNoteFilesList(GetEarlyNoteFileListParam getEarlyNoteFileListParam);

    List<NoteListVO> getTodayNoteRecordsList(long userId);

    List<NoteListVO> getEarlyNoteRecordsList(long userId, Integer pageNum);

    void deleteNote(long noteId);


}
