package com.reward.rewardapi.service;

import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Payment;
import com.reward.rewardapi.model.Product;
import com.reward.rewardapi.model.PurchasedProduct;
import com.reward.rewardapi.model.PurchasedProductMonth;

import jakarta.validation.Valid;

public interface RewardService {

	ResponseEntity<?> addCustomer(@Valid Customer customer, BindingResult bindingResult);

	ResponseEntity<?> createProduct(@Valid Product product, BindingResult bindingResult);

	Customer findCustomerByName(String cname);

	Product findProductByName(String pname);

	void calculateRewardPoints(Customer customerObj, Product productObj);

	Customer updateCutomerById(Customer customerObj);

	Product updateProductById(Product productObj, Integer cid);

	Payment insertPayment(Product productObj);

	PurchasedProduct addPurchaseProduct(Customer updateCustomer, Product updateProduct, Payment paymentObj);

	HashMap<Integer, Date> parseDate(String startDate, String endDate) throws ParseException;

	List<Product> findProductByStartDateAndEndDate(HashMap<Integer, Date> parsedDate);

	List<PurchasedProductMonth> addPurchasedProductMonth(List<Product> productObj);

}
