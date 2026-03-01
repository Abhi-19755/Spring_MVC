package com.app.DTO;

import com.app.entity.Category;

public class BookDTO {
	
	 private long id;
	 private String title;
	 private String author;
	 private String description;
	 private String imageURL;
	 private Category category;
	 private double price;
	 private int stock;
	 
	 
	 public long getId() {
		 return id;
	 }
	 public void setId(long id) {
		 this.id = id;
	 }
	 public String getTitle() {
		 return title;
	 }
	 public void setTitle(String title) {
		 this.title = title;
	 }
	 public String getAuthor() {
		 return author;
	 }
	 public void setAuthor(String author) {
		 this.author = author;
	 }
	 
	 public String getDescription() {
			return description;
		}
		 public void setDescription(String description) {
			 this.description = description;
		 }
	 
	 
	 public String getImageURL() {
			return imageURL;
		}
		 public void setImageURL(String imageURL) {
			 this.imageURL = imageURL;
		 }
	 public Category getCategory() {
		 return category;
	 }
	 public void setCategory(Category category) {
		 this.category = category;
	 }
	 public double getPrice() {
		 return price;
	 }
	 public void setPrice(double price) {
		 this.price = price;
	 }
	 public int getStock() {
		 return stock;
	 }
	 public void setStock(int stock) {
		 this.stock = stock;
	 }
	 
	 
	

}
