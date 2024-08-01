package cn.postgraduate.postgraduateapi.pojo.entity;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class Note {
    private long id;
    private String title;
    private String description;
    private Date createTime;
    private Date updateTime;
    private long userId;

}
