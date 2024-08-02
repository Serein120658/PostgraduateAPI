package cn.postgraduate.postgraduateapi.user.pojo.dto;

import lombok.Data;

@Data
public class UserLoginDTO {

    private long phone;
    private String password;
}
