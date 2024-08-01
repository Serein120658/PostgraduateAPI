package cn.postgraduate.postgraduateapi.mapper;

import cn.postgraduate.postgraduateapi.pojo.dto.UserLoginDTO;
import cn.postgraduate.postgraduateapi.pojo.entity.File;
import cn.postgraduate.postgraduateapi.pojo.entity.Note;
import cn.postgraduate.postgraduateapi.pojo.vo.UserVO;



public interface UserMapper {

    UserVO login(UserLoginDTO userLoginDTO);

    int uploadNote(Note note);

    int uploadFile(File file);
}
