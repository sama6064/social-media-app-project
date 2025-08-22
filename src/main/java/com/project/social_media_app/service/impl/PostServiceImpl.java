package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.request.PostAddRequest;
import com.project.social_media_app.dto.request.PostUpdateRequest;
import com.project.social_media_app.dto.response.PostResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.repository.UserRepository;
import com.project.social_media_app.service.PostService;
import com.project.social_media_app.utils.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final PostMapper postMapper;



    @Override
    public PostResponse createPost(PostAddRequest request, Long userId){
        Post post = postMapper.toEntity(request,userId);
        Post savedPost = postRepository.save(post);
        return postMapper.toResponse(savedPost);
    }
    @Override
    public List<PostResponse> getAllPosts() {
        return postMapper.toResponse(postRepository.findAll());
    }

    @Override
    public PostResponse getPostById(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        return postMapper.toResponse(post);
    }

    @Override
    public void deletePost(Long postId, Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        checkIfUserExists(userId);
        if (!post.getUser().getId().equals(userId)) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED_ACTION);
        }
        postRepository.delete(post);
    }

    @Override
    public List<PostResponse> getAllPostsByUserId(Long userId) {
        checkIfUserExists(userId);
        return postMapper.toResponse(postRepository.findAllByUserId(userId));
    }

    @Override
    public PostResponse updatePostById(PostUpdateRequest request, Long postId, Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new BusinessException(ErrorCode.POST_NOT_FOUND));
        checkIfUserExists(userId);
        if (!post.getUser().getId().equals(userId)) {
            throw new BusinessException(ErrorCode.UNAUTHORIZED_ACTION);
        }
        postMapper.mergePostInfo(post,request);
        Post savedPost = postRepository.save(post);
        return postMapper.toResponse(savedPost);
    }

    @Override
    public List<PostResponse> getFeed(Long userId, Pageable pageable) {
        checkIfUserExists(userId);
        Pageable sortedPageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by("createdAt").descending()
        );
        Page<Post> feedPosts = postRepository.findFeedByUserId(userId, sortedPageable);
        if (feedPosts.isEmpty()) {
            throw new BusinessException(ErrorCode.EMPTY_FEED_FOR_USER);
        }
        return postMapper.toResponse(feedPosts.getContent());
    }


    private void checkIfUserExists(Long id) {
        if (!userRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
    }
}
