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

import com.example.demo.model.Post;
import com.example.demo.model.Tag;
import com.example.demo.service.TagService;



@RestController
@RequestMapping("/api/tag")
public class TagController {
	
	private TagService tagService;
	
	public TagController(TagService tagService) {
		this.tagService = tagService;
	}
	
	
	@GetMapping
	public ResponseEntity<List<Tag>> allTag(){
		List<Tag> Tag = tagService.getAllTags();
		return ResponseEntity.ok(Tag);
	}
	
	@PostMapping
	public ResponseEntity<Tag> createTag(@RequestBody Tag tag){
		Tag newtag = tagService.createTag(tag); 
		return ResponseEntity.ok(newtag);
	}
	
	@GetMapping("/{tagId}")
	public ResponseEntity<Tag> getTag(@PathVariable Long tagId){
		Tag tag = tagService.getTagById(tagId);
		return ResponseEntity.ok(tag);
	}
	
	@PutMapping("/{tagId}")
	public ResponseEntity<Tag> updateTag(@PathVariable long tagId, @RequestBody Tag tag){
		Tag updatedtag = tagService.updateTag( tag);
		return ResponseEntity.ok(updatedtag);
	}
	
	@DeleteMapping("/{tagId}")
	public ResponseEntity<Boolean> deletetag(@PathVariable Long tagId){
		Boolean  tag = tagService.deleteTag(tagId);
		return ResponseEntity.ok(tag);
	}
	
	@GetMapping("/{postId}/posts")
	public ResponseEntity<List<Post>> getPostsByTag(@PathVariable Long postId){
		return ResponseEntity.ok(tagService.getPostByTag(postId));
	}



}
