package com.app.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Books")
public class BookEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	

	private String title;
	
	private String author;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Category category;
	
	private double price;
	
	private int stock;
	
	private String description;
	
	private String imageURL;
	
	
	@ManyToOne
	@JoinColumn(name = "seller_id")
	private UserEntity seller;


	public BookEntity(long id, String title, String author, Category category , double price, int stock, String description,
			String imageURL, UserEntity seller) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.category = category;
		this.price = price;
		this.stock = stock;
		this.description = description;
		this.imageURL = imageURL;
		this.seller = seller;
	}


	public BookEntity() {
		super();
	}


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


	public UserEntity getSeller() {
		return seller;
	}


	public void setSeller(UserEntity seller) {
		this.seller = seller;
	}


	@Override
	public String toString() {
		return "BookEntity [id=" + id + ", title=" + title + ", author=" + author + ", category=" + category
				+ ", price=" + price + ", stock=" + stock + ", description=" + description + ", imageURL=" + imageURL
				+ ", seller=" + seller + "]";
	}


	

	

}
