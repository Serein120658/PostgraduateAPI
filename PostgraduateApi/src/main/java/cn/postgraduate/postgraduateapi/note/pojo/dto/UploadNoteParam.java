package cn.postgraduate.postgraduateapi.note.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class UploadNoteParam {
    @Schema(description = "用户id")
    private long userId;

    @Schema(description = "笔记标题")
    private String title;

    @Schema(description = "笔记描述")
    private String description;

    // 文件列表
    @Schema(description = "文件列表")
    private List<MultipartFile> fileList;
}
