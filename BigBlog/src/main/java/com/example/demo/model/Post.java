package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "posts")
public class Post {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "title")
	private String title;
	
	@Column(name = "content")
	private String content;

	@Column(name = "timestamp")
	private LocalDateTime timestamp;

	@Column(name = "slug")
	private String slug;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "author_Id")
	private User author;

	@OneToMany(mappedBy = "post",  cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Comment> comments;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "category_id")
	private Category category;

	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
		    name = "post_tags",
		    joinColumns = @JoinColumn(name = "post_id"),
		    inverseJoinColumns = @JoinColumn(name = "tag_id")
		)
	@JsonIgnore
	private Set<Tag> tags;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
	}

	public User getAuthor() {
		return author;
	}

	public void setAuthor(User author) {
		this.author = author;
	}

	public List<Comment> getComments() {
		return comments;
	}

	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public Set<Tag> getTags() {
		return tags;
	}

	public void setTags(Set<Tag> tags) {
		this.tags = tags;
	}

	public Post(String title, String content, LocalDateTime timestamp, String slug, User author, List<Comment> comments,
			Category category, Set<Tag> tags) {
		super();
		this.title = title;
		this.content = content;
		this.timestamp = timestamp;
		this.slug = slug;
		this.author = author;
		this.comments = comments;
		this.category = category;
		this.tags = tags;
	}
	
	public Post() {
		super();
	}

}
