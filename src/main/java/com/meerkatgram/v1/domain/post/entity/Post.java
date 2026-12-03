package com.meerkatgram.v1.domain.post.entity;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Post {
    private Long id;
    private  Long user_id;
    private  String content;
    private String image;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private LocalDateTime deleted_at;
}
