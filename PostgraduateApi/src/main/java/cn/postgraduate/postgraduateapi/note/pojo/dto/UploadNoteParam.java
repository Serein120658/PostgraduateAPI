package cn.postgraduate.postgraduateapi.note.pojo.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class UploadNoteParam {
    private long userId;

    private String title;
    private String description;

    // 文件列表
    private List<MultipartFile> fileList;
}
