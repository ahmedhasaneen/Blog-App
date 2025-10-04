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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Post;
import com.example.demo.service.PostService;

@RestController
@RequestMapping("/api/posts")
public class PostController {
	private final PostService postService;

	public PostController(PostService postService) {
		this.postService = postService;
	}

	@GetMapping
	public ResponseEntity<List<Post>> getAllPosts() {
		List<Post> posts = postService.getAllPosts();
		return ResponseEntity.ok(posts);
	}

	// Remember that
	//this is should not be here 
	//it should be in the userController 
	// and implement in a different way
	@PostMapping("/create")
	public ResponseEntity<Post> createPost(@RequestBody Post post) {
		return ResponseEntity.ok(postService.createPost(post));
	}

	@GetMapping("/id/{postId}")
	public ResponseEntity<Post> getPostById(@PathVariable Long postId){
		return ResponseEntity.ok(postService.getPostById(postId));
	}

	@GetMapping("/category/{categoryId}")
	public ResponseEntity<List<Post>> getPostByCategory(@PathVariable Long categoryId) {
		return ResponseEntity.ok(postService.getPostsByCategory(categoryId));
	}
	@GetMapping("/author/{autherId}")
	public ResponseEntity<List<Post>> getPostByAuther(@PathVariable Long autherId) {
		return ResponseEntity.ok(postService.getPostsByAuthor(autherId));
	}
	@GetMapping("/slug/{slug}")
	public ResponseEntity<Post> getPostBySlug(@PathVariable String slug) {
		return ResponseEntity.ok(postService.getPostBySlug(slug));
	}

	@PutMapping("/{postId}")
	public ResponseEntity<Post> updatePost(@PathVariable Long postId, @RequestBody Post post) {
		  System.out.println("Received userId: " + postId); // Debugging line
		return ResponseEntity.ok(postService.updatePost(post));
	}

	@DeleteMapping("/{postId}")
	public ResponseEntity<String> deletePost(@PathVariable Long postId) {
		boolean deleted = postService.deletePost(postId);
		if (deleted) {
			return ResponseEntity.ok("the post with id :" +postId + " is deleted successfully" );
		} else {
			return ResponseEntity.ok("there is something wrong ,fix it now");
		}
	}
	
	@GetMapping("/search")
	public ResponseEntity<List<Post>> searchMethod(@RequestParam String keyword){
		return ResponseEntity.ok(postService.searchPosts(keyword));
	}
	
	

}
