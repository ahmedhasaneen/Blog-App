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

import com.example.demo.model.Category;
import com.example.demo.service.CategoryService;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
	
	private CategoryService categoryService;
	
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}
	
	
	@GetMapping
	public ResponseEntity<List<Category>> allCategory(){
		List<Category> categories = categoryService.getallCategories();
		return ResponseEntity.ok(categories);
	}
	
	@PostMapping
	public ResponseEntity<Category> createCategory(@RequestBody Category category){
		Category newCategory = categoryService.createCategory(category); 
		return ResponseEntity.ok(newCategory);
	}
	
	@GetMapping("/{categoryId}")
	public ResponseEntity<Category> getCategory(@PathVariable Long categoryId){
		Category category = categoryService.getCategoryById(categoryId);
		return ResponseEntity.ok(category);
	}
	
	@PutMapping("/{categoryId}")
	public ResponseEntity<Category> updateCategory(@PathVariable long categoryId, @RequestBody Category category){
		Category updatedCategory = categoryService.updateCategory( categoryId, category);
		return ResponseEntity.ok(updatedCategory);
	}
	
	@DeleteMapping("/{categoryId}")
	public ResponseEntity<Boolean> deleteCategory(@PathVariable Long categoryId){
		Boolean  category = categoryService.deleteCategory(categoryId);
		return ResponseEntity.ok(category);
	}
	
	

}
