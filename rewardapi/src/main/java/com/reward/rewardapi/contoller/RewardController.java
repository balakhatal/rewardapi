package com.reward.rewardapi.contoller;

import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Payment;
import com.reward.rewardapi.model.Product;
import com.reward.rewardapi.model.PurchasedProduct;
import com.reward.rewardapi.model.PurchasedProductMonth;
import com.reward.rewardapi.service.RewardService;

import jakarta.validation.Valid;

@RestController
public class RewardController {

	@Autowired
	private RewardService rewardService;

	@PostMapping("/addCustomer")
	public ResponseEntity<?> addCustomer(@Valid @RequestBody Customer customer, BindingResult bindingResult) {

		return rewardService.addCustomer(customer, bindingResult);

	}

	@PostMapping("/createProduct")
	public ResponseEntity<?> createProduct(@Valid @RequestBody Product product, BindingResult bindingResult) {

		return rewardService.createProduct(product, bindingResult);

	}

	@GetMapping("/purchaseProduct/{cname}/{pname}")
	public ResponseEntity<PurchasedProduct> purchaseProduct(@PathVariable String cname, @PathVariable String pname) {

		Customer customerObj = rewardService.findCustomerByName(cname);

		Product productObj = rewardService.findProductByName(pname);

		rewardService.calculateRewardPoints(customerObj, productObj);

		Customer updateCustomer = rewardService.updateCutomerById(customerObj);

		Product updateProduct = rewardService.updateProductById(productObj, updateCustomer.getCid());

		Payment paymentObj = rewardService.insertPayment(productObj);

		PurchasedProduct purchasedProduct = rewardService.addPurchaseProduct(updateCustomer, updateProduct, paymentObj);

		return new ResponseEntity<PurchasedProduct>(purchasedProduct, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/rewardpointsPerMonth/{startDate}/{endDate}")
	public ResponseEntity<?> RewardsPerMonth(@PathVariable String startDate, @PathVariable String endDate)
			throws ParseException {

		HashMap<Integer, Date> parsedDate = rewardService.parseDate(startDate, endDate);

		List<Product> productObj = rewardService.findProductByStartDateAndEndDate(parsedDate);

		List<PurchasedProductMonth> purchasedProduct = rewardService.addPurchasedProductMonth(productObj);

		return new ResponseEntity<List<PurchasedProductMonth>>(purchasedProduct, HttpStatusCode.valueOf(200));

	}

}
