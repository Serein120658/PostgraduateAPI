package cn.postgraduate.postgraduateapi.user.pojo.vo;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class NoteListVO {
    private long id;

    private String title;

    private String description;

    private Date createdTime;

    private List<FileListVO> fileList;
}
