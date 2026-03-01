package com.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.entity.BookEntity;
import com.app.entity.Category;


@Repository
public interface BookRepo extends JpaRepository<BookEntity, Long>  {
	
	
	List<BookEntity> findByCategory(Category category);
	
	List<BookEntity> findByTitle(String title);
	
	

}
