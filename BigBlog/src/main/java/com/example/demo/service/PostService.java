package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Post;
import com.example.demo.repository.PostRepository;

@Service
public class PostService {

	private PostRepository postRepository;

	public PostService(PostRepository postRepository) {
		this.postRepository = postRepository;
	}

	public Post createPost(Post post) {
		post.setTimestamp(LocalDateTime.now());
		return postRepository.save(post);
	}

	public Post updatePost(Post post) {
		Post newPost = postRepository.findById(post.getId()).orElseThrow(() -> new RuntimeException("Post not found"));

		newPost.setTitle(post.getTitle());
		newPost.setContent(post.getContent());
		newPost.setCategory(post.getCategory());
		newPost.setTimestamp(LocalDateTime.now());
		newPost.setAuthor(post.getAuthor());
		newPost.setCategory(post.getCategory());
		newPost.setComments(post.getComments());
		newPost.setSlug(post.getSlug());

		return postRepository.save(newPost);
	}

	public boolean deletePost(Long id) {
		if (!(postRepository.existsById(id))) {
			throw new RuntimeException("Post not found");
		}
		postRepository.deleteById(id);
		return true;
	}

	public List<Post> getAllPosts() {
		return postRepository.findAll();
	}

	public Post getPostById(Long id) {
		return postRepository.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
	}

	public List<Post> getPostsByCategory(Long categoryId) {
		return postRepository.findByCategoryId(categoryId);
	}

	public List<Post> getPostsByAuthor(Long authorId) {
		return postRepository.findByAuthorId(authorId);
	}

	public List<Post> searchPosts(String word) {
		return postRepository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(word, word);
	}

    public Post getPostBySlug(String slug) {
        return postRepository.findBySlug(slug);
    }

}
