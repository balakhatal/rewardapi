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
import com.reward.rewardapi.service.CustomerService;
import com.reward.rewardapi.service.PaymentService;
import com.reward.rewardapi.service.ProductService;

import jakarta.validation.Valid;

@RestController
public class RewardController {

	@Autowired
	private CustomerService customerService;

	@Autowired
	private ProductService productService;

	@Autowired
	private PaymentService paymentService;

	static Integer rewardpoints = 0;

	static Integer rewardpointsDay = 0;

	@PostMapping("/addCustomer")
	public ResponseEntity<?> addCustomer(@Valid @RequestBody Customer customer, BindingResult bindingResult) {

		return customerService.addCustomer(customer, bindingResult);

	}

	@PostMapping("/createProduct")
	public ResponseEntity<?> createProduct(@Valid @RequestBody Product product, BindingResult bindingResult) {

		return productService.createProduct(product, bindingResult);

	}

	@GetMapping("/purchaseProduct/{cname}/{pname}")
	public ResponseEntity<PurchasedProduct> purchaseProduct(@PathVariable String cname, @PathVariable String pname) {

		Customer customerObj = customerService.findCustomerByName(cname);

		Product productObj = productService.findProductByName(pname);

		customerService.calculateRewardPoints(rewardpoints, rewardpointsDay, customerObj, productObj);

		Customer updateCustomer = customerService.updateCutomerById(customerObj);

		Product updateProduct = productService.updateProductById(productObj, updateCustomer.getCid());

		Payment paymentObj = paymentService.insertPayment(productObj);

		PurchasedProduct purchasedProduct = productService.addPurchaseProduct(updateCustomer, updateProduct,
				paymentObj);

		return new ResponseEntity<PurchasedProduct>(purchasedProduct, HttpStatusCode.valueOf(200));
	}

	@GetMapping("/rewardpointsPerMonth/{cname}/{startDate}/{endDate}")
	public ResponseEntity<PurchasedProductMonth> RewardsPerMonth(@PathVariable String cname,
			@PathVariable String startDate, @PathVariable String endDate) throws ParseException {
		Customer customerObj = customerService.findCustomerByName(cname);

		HashMap<Integer, Date> parsedDate = customerService.parseDate(startDate, endDate);

		List<Product> productObj = productService.findProductByCustomerNameAndStartDateAndEndDate(customerObj,
				parsedDate);

		PurchasedProductMonth purchasedProduct = productService.addPurchasedProductMonth(customerObj, productObj);

		return new ResponseEntity<PurchasedProductMonth>(purchasedProduct, HttpStatusCode.valueOf(200));

	}

}
