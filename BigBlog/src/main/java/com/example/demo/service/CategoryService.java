package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;

@Service
public class CategoryService {

	private final CategoryRepository categoryRepository;

	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	public Category createCategory(Category category) {
		if (categoryRepository.existsByName(category.getName())) {
			throw new RuntimeException("the Category is already exist");
		} else {
			return categoryRepository.save(category);
		}
	}

	public Category updateCategory( Long Id, Category category) {

		Category newCategory = categoryRepository.findById(Id)
				.orElseThrow(() -> new RuntimeException("Category not found"));

		newCategory.setName(category.getName());
		newCategory.setDescription(category.getDescription());

		return categoryRepository.save(newCategory);
	}

	public boolean deleteCategory(Long id) {
		if (!(categoryRepository.existsById(id))) {
			throw new RuntimeException("Category not found");
		}
		categoryRepository.deleteById(id);
		return true;

	}

	public Category getCategoryById(Long id) {
		return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not Found"));
	}

	public List<Category> getallCategories() {
		return categoryRepository.findAll();
	}

}
