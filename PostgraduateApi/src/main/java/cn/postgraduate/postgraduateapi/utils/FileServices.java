package cn.postgraduate.postgraduateapi.utils;

import cn.postgraduate.postgraduateapi.mapper.UserMapper;
import cn.postgraduate.postgraduateapi.pojo.entity.File;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class FileServices {

    private static final String UPLOAD_DIR = "./img";
    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    @Autowired
    private UserMapper userMapper;

    public File saveFile(MultipartFile file, long noteId) {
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

        // 设置文件路径
        String filePath = UPLOAD_DIR + newFileName;
        fileEntity.setFilePath(filePath);

        // 保存文件实体到数据库
        userMapper.uploadFile(fileEntity);

        // 保存文件到磁盘
        Path path = Paths.get(filePath);
        try{
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        }catch (Exception e){
            e.printStackTrace();
        }


        return fileEntity;
    }
}