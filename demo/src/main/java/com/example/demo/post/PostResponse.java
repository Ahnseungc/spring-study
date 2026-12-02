package com.example.demo.post;



public record PostResponse(Long id, String title, String content){

    public static PostResponse from(Post post){
         return new PostResponse(post.getId(), post.getTitle(), post.getContent());
    }

}