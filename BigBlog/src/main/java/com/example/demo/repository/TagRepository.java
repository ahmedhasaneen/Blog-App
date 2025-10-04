package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Tag;
import java.util.List;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long>{
	List<Tag> findByName(String name);

	boolean existsByName(String name);
}
