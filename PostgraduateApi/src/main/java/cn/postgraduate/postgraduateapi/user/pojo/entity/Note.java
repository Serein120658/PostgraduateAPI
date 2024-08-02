package cn.postgraduate.postgraduateapi.user.pojo.entity;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class Note {
    private long id;
    private String title;
    private String description;
    private Date createdTime;
    private Date updatedAt;
    private long userId;

}
