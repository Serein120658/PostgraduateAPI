package cn.postgraduate.postgraduateapi.note.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Note {
    private long id;
    private String title;
    private String description;
    private LocalDateTime createdTime;
    private LocalDateTime updatedAt;
    private long userId;

}
