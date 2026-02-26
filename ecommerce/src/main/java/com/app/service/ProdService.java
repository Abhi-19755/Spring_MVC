package com.app.service;

import java.util.List;

import com.app.entity.Product;

public interface ProdService {
	
	public Product addProduct(Product p);
	public Product updateProduct(Product p,int id);
	public Product getProductByID(int id);
	public List<Product> getProducts();
	public void deleteProduct(int id);

}
