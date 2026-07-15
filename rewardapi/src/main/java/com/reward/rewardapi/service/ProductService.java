package com.reward.rewardapi.service;

import java.util.Date;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Product;

@Service
public interface ProductService {

	

	ResponseEntity<Product> createProduct(Product product);

	Product findProductByName(String pname);

	Product updateProductById(Product productObj, Integer cid);

	List<Product> findProductByCustomerNameAndStartDateAndEndDate(Customer customerObj, Date sdate, Date edate);


}
