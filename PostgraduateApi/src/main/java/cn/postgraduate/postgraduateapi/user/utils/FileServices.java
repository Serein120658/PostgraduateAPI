package cn.postgraduate.postgraduateapi.user.utils;

import cn.postgraduate.postgraduateapi.user.mapper.UserMapper;
import cn.postgraduate.postgraduateapi.user.pojo.entity.File;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

@Slf4j
@Service
public class FileServices {

    private static final String UPLOAD_DIR = "./PostgraduateApi/src/main/resources/static/img";
    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    @Autowired
    private UserMapper userMapper;

    public File saveFile(MultipartFile file, long noteId) {
        try {
            // 创建File实体对象
            File fileEntity = new File();
            fileEntity.setOriginalFileName(file.getOriginalFilename());
            fileEntity.setFileSize(file.getSize());
            fileEntity.setFileType(file.getContentType());
            fileEntity.setNoteId(noteId);

            // 生成新文件名
            String timestamp = SDF.format(new Date());
            String fileExtension = FilenameUtils.getExtension(file.getOriginalFilename());
            String newFileName = timestamp + "." + fileExtension;
            fileEntity.setFileName(newFileName);

            // 构建完整的文件路径
            Path uploadPath = Paths.get(UPLOAD_DIR);
            Path filePath = uploadPath.resolve(newFileName);

            // 确保目录存在
            Files.createDirectories(uploadPath);

            // 设置文件路径（这里使用相对路径，以便于在数据库中存储和后续访问）
            fileEntity.setFilePath("/img/" + newFileName);

            // 保存文件到磁盘  下面这种方法，对于多文件和多用户上传大文件，可能会造成内存溢出，会存在很大的性能问题

            // 通过claude，对于这种情况，
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // 保存文件实体到数据库
            userMapper.uploadFile(fileEntity);

            return fileEntity;
        } catch (IOException e) {
            // 处理异常，可以抛出自定义异常或记录日志
            e.printStackTrace();
            return null;
        }
    }
}