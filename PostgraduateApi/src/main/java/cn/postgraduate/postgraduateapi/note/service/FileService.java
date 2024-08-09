package cn.postgraduate.postgraduateapi.note.service;

import cn.postgraduate.postgraduateapi.note.pojo.entity.FileEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public interface FileService {
    FileEntity saveFile(MultipartFile file, long noteId);
}
