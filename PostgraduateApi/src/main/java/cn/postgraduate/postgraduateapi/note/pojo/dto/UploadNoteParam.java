package cn.postgraduate.postgraduateapi.note.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class UploadNoteParam {
    @ApiModelProperty(value = "用户id")
    private long userId;

    @ApiModelProperty(value = "笔记标题")
    private String title;

    @ApiModelProperty(value = "笔记描述")
    private String description;

    // 文件列表
    @ApiModelProperty(value = "文件列表")
    private List<MultipartFile> fileList;
}
