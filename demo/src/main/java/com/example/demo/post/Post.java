package com.example.demo.post;

import jakarta.persistence.*;

@Entity
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String content;

    protected Post() {}// 기본 생성자

    public Post(String title, String content){
        this.title = title;
        this.content = content;
    }

    public void update(String title, String content){
             this.title = title;
             this.content = content;
    }

    public Long getId() {return id;}
    public String getTitle() {return title;}
    public String getContent() {return content;}
}