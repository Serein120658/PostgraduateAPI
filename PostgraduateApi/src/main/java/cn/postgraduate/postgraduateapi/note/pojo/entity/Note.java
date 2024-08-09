package cn.postgraduate.postgraduateapi.note.pojo.entity;

import lombok.Data;

import java.util.Date;

@Data
public class Note {
    private long id;
    private String title;
    private String description;
    private Date createdTime;
    private Date updatedAt;
    private long userId;

}
