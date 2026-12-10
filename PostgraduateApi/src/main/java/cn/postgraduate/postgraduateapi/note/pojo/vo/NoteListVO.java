package cn.postgraduate.postgraduateapi.note.pojo.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class NoteListVO {
    private long id;

    private String title;

    private String description;

    private LocalDateTime createdTime;

    private List<FileListVO> fileList;
}
