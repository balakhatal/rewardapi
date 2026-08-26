package com.reward.rewardapi.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Payment;
import com.reward.rewardapi.model.Product;
import com.reward.rewardapi.model.PurchasedProduct;
import com.reward.rewardapi.model.PurchasedProductMonth;

@Service
public interface ProductService {

	ResponseEntity<?> createProduct(Product product, BindingResult bindingResult);

	Product findProductByName(String pname);

	Product updateProductById(Product productObj, Integer cid);

	List<Product> findProductByCustomerNameAndStartDateAndEndDate(Customer customerObj,
			HashMap<Integer, Date> parsedDate);

	PurchasedProduct addPurchaseProduct(Customer updateCustomer, Product updateProduct, Payment paymentObj);

	PurchasedProductMonth addPurchasedProductMonth(Customer customerObj, List<Product> productObj);

}
