package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Comment;
import com.example.demo.repository.CommentRepository;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;

@Service
public class CommentService {

	private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentService(CommentRepository commentRepository, PostRepository postRepository, UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public Comment createComment(Comment comment) {
        if (comment.getPost() == null || !postRepository.existsById(comment.getPost().getId())) {
            throw new RuntimeException("Post does not exist");
        }
        comment.setTimestamp(LocalDateTime.now());
        return commentRepository.save(comment);
    }

    public Comment updateComment(Comment comment) {
        Comment existingComment = commentRepository.findById(comment.getId())
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        existingComment.setContent(comment.getContent());
        return commentRepository.save(existingComment);
    }

    public boolean deleteComment(Long commentId) {
        if (!commentRepository.existsById(commentId)) {
            throw new RuntimeException("Comment not found");
        }
        commentRepository.deleteById(commentId);
        return true;
    }

    public List<Comment> getCommentsByPost(Long postId) {
        if (!postRepository.existsById(postId)) {
            throw new RuntimeException("Post not found");
        }
        return commentRepository.findByPostId(postId);
    }

    public List<Comment> getCommentsByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found");
        }
        return commentRepository.findByAuthorId(userId);
    }

	public List<Comment> getComments() {
		
		return commentRepository.findAll();
		
	}

	public Comment getCommentsById(Long commentId) {
		
		return commentRepository.findById(commentId).orElseThrow(() -> new RuntimeException("Comment not found"));
	}
}
