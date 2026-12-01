package com.example.demo.post;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepositroy;

    // 생성자 주입: Spring이 PostRe
    public PostService(PostRepository postRepositroy) {
        this.postRepositroy = postRepositroy;
    }

    @Transactional
    public Post create(PostRequest request){
        return postRepositroy.save(new Post(request.title(),request.content()));
    }

    public List<Post> findAll() {
        return postRepositroy.findAll();
    }

    public Post findById(Long id){
        return postRepositroy.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"게시글이 없습니다."));
    }

    @Transactional
    public Post update(Long id, PostRequest request){
        Post post = findById(id);
        post.update(request.title(), request.content());

        return post;
    }

    @Transactional
    public void delete(Long id){
        postRepositroy.delete(findById(id));
    }
}