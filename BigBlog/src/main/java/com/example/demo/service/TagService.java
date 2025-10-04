package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Post;
import com.example.demo.model.Tag;
import com.example.demo.repository.TagRepository;

@Service
public class TagService {

	private final TagRepository tagRepository;

	public TagService(TagRepository tagRepository) {
		this.tagRepository = tagRepository;

	}

	public Tag createTag(Tag tag) {
		if (tagRepository.existsByName(tag.getName())) {
			throw new RuntimeException("tag already exist");
		}
		return tagRepository.save(tag);
	}

	public Tag updateTag(Tag tag) {
		Tag newTag = tagRepository.findById(tag.getId()).orElseThrow(() -> new RuntimeException("Tag not found"));

		newTag.setName(tag.getName());
		return tagRepository.save(newTag);

	}

	public boolean deleteTag(Long id) {
		if (!tagRepository.existsById(id)) {
			throw new RuntimeException("tag not found");
		}
		tagRepository.deleteById(id);
		return true;
	}

	public Tag getTagById(Long id) {
		return tagRepository.findById(id).orElseThrow(() -> new RuntimeException("tag not found"));
	}

	public List<Tag> getAllTags() {
		return tagRepository.findAll();
	}

	public List<Post> getPostByTag(Long tagId) {
		Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("Tag not found"));

		List<Post> post = tag.getPosts();

		return post;
	}

}
