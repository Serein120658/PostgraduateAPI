package cn.postgraduate.postgraduateapi.note.pojo.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class FileEntity {
    private long id;

    private String fileName;

    @Schema(description = "原始文件名")
    private String originalFileName;

    private String filePath;

    private long fileSize;

    private String fileType;
    @Schema(description = "笔记id")
    private long noteId;
}
