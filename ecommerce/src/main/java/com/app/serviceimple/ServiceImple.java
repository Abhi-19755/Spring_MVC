package com.app.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.entity.Product;
import com.app.repository.Productrepo;
import com.app.service.ProdService;

@Service
public class ServiceImple implements ProdService  {
	
	@Autowired
	private Productrepo repo;

	@Override
	public Product addProduct(Product p) {
		
		Product pt = repo.save(p);
		
		return pt;
	}

	@Override
	public Product updateProduct(Product p, int id) {

	    Product pt = repo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Product not found"));

	    pt.setName(p.getName());
	    pt.setCategory(p.getCategory());
	    pt.setDescription(p.getDescription());
	    pt.setPrice(p.getPrice());
	    pt.setQuantity(p.getQuantity());

	    return repo.save(pt);
	}


	@Override
	public Product getProductByID(int id) {
		
	return repo.findById(id).orElse(null);
	
	}

	@Override
	public List<Product> getProducts() {
		
		List<Product> allProducts =  repo.findAll();
		
		return allProducts;
		
	}

	@Override
	public void deleteProduct(int id) {
		
		repo.deleteById(id);
		
	}

	
	


}
