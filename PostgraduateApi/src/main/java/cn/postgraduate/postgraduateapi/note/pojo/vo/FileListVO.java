package cn.postgraduate.postgraduateapi.note.pojo.vo;

import lombok.Data;

@Data
public class FileListVO {
    private long id;

    private String fileName;

    private String filePath;

    private String originalFileName;

    private String fileType;
}
