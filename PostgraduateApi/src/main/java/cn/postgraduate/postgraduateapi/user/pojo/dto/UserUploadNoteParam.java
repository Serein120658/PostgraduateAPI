package cn.postgraduate.postgraduateapi.user.pojo.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
public class UserUploadNoteParam {
    private long userId;

    private String title;
    private String description;

    // 文件列表
    private List<MultipartFile> fileList;
}
