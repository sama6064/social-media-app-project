package com.project.social_media_app.service.impl;

import com.project.social_media_app.dto.request.PostAddRequest;
import com.project.social_media_app.dto.response.PostResponse;
import com.project.social_media_app.exception.BusinessException;
import com.project.social_media_app.exception.ErrorCode;
import com.project.social_media_app.model.Post;
import com.project.social_media_app.model.PostImage;
import com.project.social_media_app.repository.PostRepository;
import com.project.social_media_app.repository.UserRepository;
import com.project.social_media_app.service.PostService;
import com.project.social_media_app.utils.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final PostMapper postMapper;



    @Override
    public PostResponse createPost(List<MultipartFile> files, PostAddRequest request, Long userId){
        Post post = postMapper.toEntity(request,userId);
        if (!files.isEmpty()) {
            List<PostImage> postImageList = new ArrayList<>();
            for(MultipartFile file : files){
                try {
                    PostImage postImage = new PostImage();
                    postImage.setFileName(file.getOriginalFilename());
                    postImage.setFileType(file.getContentType());
                    postImage.setImage(new SerialBlob(file.getBytes()));
                    postImageList.add(postImage);
                }catch (IOException | SQLException e){
                    throw new RuntimeException(e.getMessage());
                }
            }
            post.setPostImages(postImageList);
        }
        return postMapper.toResponse(post);
    }
    @Override
    public List<PostResponse> getAllPosts() {
        return postMapper.toResponses(postRepository.findAll());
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
        return postMapper.toResponses(postRepository.findAllByUserId(userId));
    }

    private void checkIfUserExists(Long id) {
        if (!userRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
    }
}
