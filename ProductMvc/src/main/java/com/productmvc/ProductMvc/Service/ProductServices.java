package com.productmvc.ProductMvc.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.productmvc.ProductMvc.Entity.Product;
import com.productmvc.ProductMvc.Repo.Database;

@Service
public class ProductServices {
	
	@Autowired
	Database db;


	public List<Product> getAllProducts() {
		
		return db.findAll();
		// TODO Auto-generated method stub
		
	}

	public Product getOne(String name) {
		// TODO Auto-generated method stub
		return db.findByName(name);
	}

	public void addProduct(Product p) {
		// TODO Auto-generated method stub
		db.save(p);
		
	}


}
