package com.example.demo.post;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import com.example.demo.common.exception.BusinessException;
import com.example.demo.common.exception.ErrorCode;

@Service
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;

    // 생성자 주입: Spring이 PostRepository를 알아서 넣어 줌 (DI)
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Transactional
    public PostResponse create(PostRequest request) {
        Post saved = postRepository.save(new Post(request.title(), request.content()));
        return PostResponse.from(saved);
    }

    public List<PostResponse> findAll() {
        return postRepository.findAll().stream()
                .map(PostResponse::from)
                .toList();
    }

    public PostResponse findById(Long id) {
        return PostResponse.from(getPost(id));
    }

    @Transactional
    public PostResponse update(Long id, PostRequest request) {
        Post post = getPost(id);
        post.update(request.title(), request.content());
        return PostResponse.from(post);
    }

    @Transactional
    public void delete(Long id) {
        postRepository.delete(getPost(id));
    }

    // 엔티티를 직접 다루는 건 Service 내부에서만
    private Post getPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
    }
}
