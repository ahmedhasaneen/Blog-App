package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Comment;
import com.example.demo.service.CommentService;


@RestController
@RequestMapping("/api/comment")
public class CommentController {

	private CommentService commentService;
	
	public CommentController(CommentService commentService) {
		this.commentService = commentService;
	}
	
	@GetMapping
	public ResponseEntity<List<Comment>> getAllComment(){
		return ResponseEntity.ok(commentService.getComments());
	}
	
	@PostMapping
	public ResponseEntity<Comment> postMethodName(@RequestBody Comment comment) {
		return ResponseEntity.ok(commentService.createComment(comment));
	}
	
	@GetMapping("/{commentId}")
	public ResponseEntity<Comment> getCommentById(@PathVariable Long commentId) {
		return ResponseEntity.ok(commentService.getCommentsById(commentId));
	}
	
	@PutMapping("/{commentId}")
	public ResponseEntity<Comment> updateComment(@PathVariable("commentId") Long commentId, @RequestBody Comment comment){
		return ResponseEntity.ok(commentService.updateComment(comment));
	}
	
	@DeleteMapping("/{commentId}")
	public ResponseEntity<Boolean> deleteComment(@PathVariable("commentId") Long commentId) {
		return ResponseEntity.ok(commentService.deleteComment(commentId));
	}
	
	@GetMapping("/post/{postId}")
	public ResponseEntity<List<Comment>> getAllCommentByPost(@PathVariable Long postId) {
		return  ResponseEntity.ok(commentService.getCommentsByPost(postId));
	}
	
	
	
}
