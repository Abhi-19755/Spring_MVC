package com.app.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.DTO.BookDTO;
import com.app.entity.Category;
import com.app.service.BookService;

@Controller
@RequestMapping("/api/books")
public class BookController {
	
	@Autowired
	private BookService bookService;
	
	@PostMapping
	 public BookDTO addBook(@RequestBody BookDTO dto) {
		 return bookService.addBook(dto);
	 }
	 
	 @GetMapping("/{id}")
	 public BookDTO getBookById(@PathVariable long id) {
		 return bookService.getBookById(id);
	 }
	 
	 @GetMapping
	 public List<BookDTO> getAllBooks(){
		 return bookService.getAllBooks();
	 }
	 
	 @GetMapping("/category/{category}")
	 public List<BookDTO> getBookByCategory(@PathVariable Category category){
		 return bookService.getBookByCategory(category);
	 }
	 
	 
	 @PutMapping("/{id}")
	 public BookDTO updateBook(@PathVariable long id,@RequestBody BookDTO dto) {
		 return bookService.updateBook(id, dto);
	 }
	 
	 @DeleteMapping("/{id}")
	 public void deleteBookd(@PathVariable long id) {
		 bookService.deleteBook(id);
	 }
	 

}
