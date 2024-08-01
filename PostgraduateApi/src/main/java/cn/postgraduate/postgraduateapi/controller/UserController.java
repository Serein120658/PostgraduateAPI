package cn.postgraduate.postgraduateapi.controller;

import cn.postgraduate.postgraduateapi.common.response.JsonResult;
import cn.postgraduate.postgraduateapi.common.response.StatusCode;
import cn.postgraduate.postgraduateapi.pojo.dto.UserLoginDTO;
import cn.postgraduate.postgraduateapi.mapper.UserMapper;
import cn.postgraduate.postgraduateapi.pojo.dto.UserUploadNoteDTO;
import cn.postgraduate.postgraduateapi.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.pojo.vo.UserVO;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@Slf4j
@Api(tags = "用户模块")
@RestController
@RequestMapping("/v1/users/api/")
public class UserController {

    // 自动装配
    @Autowired
    private UserMapper userMapper;

    @PostMapping("login")
    public JsonResult login(@RequestBody UserLoginDTO userLoginDTO) {

        log.debug("login" + userLoginDTO.toString());

        UserVO userVO = userMapper.login(userLoginDTO);
        if (userVO == null) {
            return new JsonResult(StatusCode.PHONE_PASSWORD_ERROR);
        }
        return JsonResult.success(userVO);
    }

    /**
     * 上传笔记
     * 思路  将文件基本信息写入数据库
     *      先将基本的
     *  使用字节流读取文件并写入指定文件夹下
     * @param userUploadNoteDTO
     * @return
     */
    @PostMapping("uploadNote")
    public JsonResult uploadNote(@ModelAttribute UserUploadNoteDTO userUploadNoteDTO){

        log.debug("uploadNote" + userUploadNoteDTO.toString());
        try {
            log.debug("用户ID: " + userUploadNoteDTO.getUserId());
            log.debug("标题: " + userUploadNoteDTO.getTitle());
            log.debug("描述: " + userUploadNoteDTO.getDescription());
            // 上面的数据插入到note表
            Note note = new Note();
            note.setTitle(userUploadNoteDTO.getTitle());
            note.setDescription(userUploadNoteDTO.getDescription());
            note.setUserId(userUploadNoteDTO.getUserId());
            note.setCreateTime(new Date());
            note.setUpdateTime(new Date());

//            userMapper.uploadNote(note);

            List<MultipartFile> files = userUploadNoteDTO.getFileList();
            for (int i = 0; i < files.size(); i++) {
                MultipartFile file = files.get(i);
                log.debug("文件 " + (i+1) + ":");
                log.debug("  名称: " + file.getOriginalFilename());
                log.debug("  大小: " + file.getSize() + " bytes");
                log.debug("  类型: " + file.getContentType());

                // 这里可以添加保存文件的逻辑
                // saveFile(file);
            }

            // 处理笔记上传逻辑
            // ...

        } catch (Exception e) {
            log.error("笔记上传失败", e);
        }

        return JsonResult.success();
    }

}
