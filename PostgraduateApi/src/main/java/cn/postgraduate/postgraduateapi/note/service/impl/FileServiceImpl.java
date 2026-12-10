package cn.postgraduate.postgraduateapi.note.service.impl;


import cn.postgraduate.postgraduateapi.base.exception.ServiceException;
import cn.postgraduate.postgraduateapi.base.response.StatusCode;
import cn.postgraduate.postgraduateapi.note.mapper.NoteMapper;
import cn.postgraduate.postgraduateapi.note.pojo.entity.FileEntity;
import cn.postgraduate.postgraduateapi.note.service.FileService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@Service
public class FileServiceImpl implements FileService {

    private static final String FILE_NAME_START = "Postgraduate";
    private static final String UPLOAD_DIR = "./noteFiles/img";
    // 设置时间格式   年月日时分秒毫秒（DateTimeFormatter 线程安全）
    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");

    @Autowired
    private NoteMapper noteMapper;

    @Override
    public FileEntity saveFile(MultipartFile file, long noteId) {
        log.debug("saveFile: file={}, noteId={}", file, noteId);
        try {
            var fileEntity = new FileEntity();
            fileEntity.setNoteId(noteId);
            fileEntity.setOriginalFileName(file.getOriginalFilename());
            fileEntity.setFileSize(file.getSize());
            fileEntity.setFileType(file.getContentType());

            // 生成新的文件名
            var timestamp = TIMESTAMP_FORMATTER.format(LocalDateTime.now());
            // 获取文件后缀
            var fileExtension = FilenameUtils.getExtension(file.getOriginalFilename());
            // 对于文件名，可以使用java中的uuid去创建随机的文件名，但是不怎么能读懂，所以使用时间戳

            var newFileName = FILE_NAME_START + "_" + timestamp + "." + fileExtension;
            fileEntity.setFileName(newFileName);

            // 构建完整的路径
            var uploadPath = Path.of(UPLOAD_DIR);
            // 创建文件
            var filePath = uploadPath.resolve(newFileName);

            // 确保目录存在
            Files.createDirectories(uploadPath);

            // 也可以使用tansferToFile()方法，但是需要处理异常
            // 前提先创建file对象
            // File file = new File(path);  path 文件存放的路径
            // file.transferTo(filePath);

            // 设置文件路径（这里使用相对路径，以便于在数据库中存储和后续访问）
            fileEntity.setFilePath("/img/" + newFileName);

            // 保存文件到磁盘
            try (var inputStream = file.getInputStream()) {
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            }
            // 如果多文件或者上传大文件，可能会造成内存溢出，会存在很大的问题  这里在全局设置里面设置最大100mb,防止出问题

            // 保存相关的信息到数据库
            noteMapper.uploadFile(fileEntity);

            return fileEntity;
        } catch (IOException e) {
            log.debug("出现了异常：{}", e.getMessage());
            // 抛出异常
            throw new ServiceException(StatusCode.ERROR_UPLOAD_NOTE);
        }
    }
}