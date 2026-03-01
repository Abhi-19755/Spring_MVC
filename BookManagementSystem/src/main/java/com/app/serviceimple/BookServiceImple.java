package com.app.serviceimple;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.DTO.BookDTO;
import com.app.entity.BookEntity;
import com.app.entity.Category;
import com.app.repo.BookRepo;
import com.app.service.BookService;

@Service
public class BookServiceImple implements BookService {
	
	private BookRepo bookrepo;
	
	public BookServiceImple(BookRepo bookrepo) {
        this.bookrepo = bookrepo;
    }

	@Override
	public BookDTO addBook(BookDTO dto) {
		
		
		BookEntity book = new BookEntity();
		
		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setDescription(dto.getDescription());
		book.setCategory(dto.getCategory());
		book.setImageURL(dto.getImageURL());
		book.setStock(dto.getStock());
		book.setPrice(dto.getPrice());
		
	   BookEntity saveBook = bookrepo.save(book);
		
		return mapToResponse(saveBook);
		
		
	}

	@Override
	public BookDTO getBookById(long id) {

	    BookEntity book = bookrepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

	    return mapToResponse(book);
	}

	@Override
	public List<BookDTO> getAllBooks() {
		
		return bookrepo.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
		
	}

	@Override
	public List<BookDTO> getBookByCategory(Category category) {
		
		return bookrepo.findByCategory(category).stream().map(this::mapToResponse).collect(Collectors.toList());
	}

	@Override
	public BookDTO updateBook(long id, BookDTO dto) {
		
		BookEntity book = bookrepo.findById(id).orElseThrow(()-> new RuntimeException("Book not found"+id));
		
		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setDescription(dto.getDescription());
		book.setCategory(dto.getCategory());
		book.setImageURL(dto.getImageURL());
		book.setStock(dto.getStock());
		book.setPrice(dto.getPrice());
		
	    BookEntity updatedBook = 	bookrepo.save(book);
		
		return mapToResponse(updatedBook);
	}

	@Override
	public void deleteBook(long id) {

		bookrepo.deleteById(id);
		
	}
	
	private BookDTO mapToResponse(BookEntity book) {
	    BookDTO dto = new BookDTO();
	    dto.setId(book.getId());
	    dto.setTitle(book.getTitle());
	    dto.setAuthor(book.getAuthor());
	    dto.setDescription(book.getDescription());   // ✅
	    dto.setImageURL(book.getImageURL());         // ✅
	    dto.setCategory(book.getCategory());
	    dto.setPrice(book.getPrice());
	    dto.setStock(book.getStock());
	    return dto;
	}

}
