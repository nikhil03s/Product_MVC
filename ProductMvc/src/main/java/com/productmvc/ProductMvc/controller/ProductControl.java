package com.productmvc.ProductMvc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.productmvc.ProductMvc.Entity.Product;
import com.productmvc.ProductMvc.Service.ProductServices;

@RestController
public class ProductControl {
	
	@Autowired
	ProductServices services;
	
	
	@PostMapping("/add")
	public void addProduct(@RequestBody Product p)
	{
		services.addProduct(p);
	}
	
	@GetMapping("/allpro")
	public List<Product> getAllProduct(){
		return services.getAllProducts();
	}
	
	@GetMapping("/one/{name}")
	public Product getOne(@PathVariable String name) {
		return services.getOne(name);
	}
}
