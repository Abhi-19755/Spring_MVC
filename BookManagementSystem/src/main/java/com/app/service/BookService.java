package com.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.app.DTO.BookDTO;
import com.app.entity.BookEntity;
import com.app.entity.Category;

@Service
public interface BookService {

	BookDTO addBook(BookDTO dto);
	
	
	BookDTO getBookById (long id);
	
	List<BookDTO> getAllBooks ();
	
	List<BookDTO> getBookByCategory (Category category);
	
	
	BookDTO updateBook(long id,BookDTO dto);
	
	void deleteBook(long id);

	
}
