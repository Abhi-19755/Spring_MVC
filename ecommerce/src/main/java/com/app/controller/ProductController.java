package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Product;
import com.app.serviceimple.ServiceImple;

@RestController
@RequestMapping("/api/product")
public class ProductController {
	
	
	private ServiceImple service;
	
	public ProductController(ServiceImple service) {
		// TODO Auto-generated constructor stub
		this.service = service;
		
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Product>> getallProducts(){
		
		List<Product> allprod =  service.getProducts();
		
		if(allprod != null) {
			return new ResponseEntity<List<Product>>( allprod, HttpStatus.OK);
		}
		
		return new ResponseEntity<List<Product>>(HttpStatus.INTERNAL_SERVER_ERROR);

		
	}
	
	@PostMapping("/")
	public ResponseEntity<Product> addProduct(@RequestBody Product p){
		
		Product pt =  service.addProduct(p);
		
		if(pt != null) {
			return new ResponseEntity<Product>(p,HttpStatus.CREATED);
		}
		
		return new ResponseEntity<Product>(p,HttpStatus.INTERNAL_SERVER_ERROR);

	}
	
	
	
	
	
	
	

}
