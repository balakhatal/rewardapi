package com.reward.rewardapi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.reward.rewardapi.model.Product;


public interface ProductDao extends JpaRepository<Product, Integer> {

	@Query("SELECT p FROM Product p WHERE p.pname = :pname")
	Product findProductByName(String pname);

	

}
