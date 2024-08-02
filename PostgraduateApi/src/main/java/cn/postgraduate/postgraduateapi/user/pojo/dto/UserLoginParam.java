package cn.postgraduate.postgraduateapi.user.pojo.dto;

import lombok.Data;

@Data
public class UserLoginParam {

    private long phone;
    private String password;
}
