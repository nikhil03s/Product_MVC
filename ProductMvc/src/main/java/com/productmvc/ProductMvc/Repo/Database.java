package com.productmvc.ProductMvc.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.productmvc.ProductMvc.Entity.Product;

@Repository
public interface Database extends JpaRepository<Product, Integer> {

	Product findByName(String name);

	

}
