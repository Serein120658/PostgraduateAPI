package cn.postgraduate.postgraduateapi.pojo.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class UserUploadNoteDTO {
    private long userId;

    private String title;
    private String description;

    // 文件列表
    private List<MultipartFile> fileList;
}
