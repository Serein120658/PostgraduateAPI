package cn.postgraduate.postgraduateapi.user.pojo.vo;

import lombok.Data;

@Data
public class UserVO {
    private long id;

    private String nickname;

    private String username;

    private String phone;

    private int age;

    private String avatar;
}
