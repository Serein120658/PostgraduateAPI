package cn.postgraduate.postgraduateapi.note.pojo.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class FileEntity {
    private long id;

    private String fileName;

    @ApiModelProperty(value = "原始文件名")
    private String originalFileName;

    private String filePath;

    private long fileSize;

    private String fileType;
    @ApiModelProperty(value = "笔记id")
    private long noteId;
}
