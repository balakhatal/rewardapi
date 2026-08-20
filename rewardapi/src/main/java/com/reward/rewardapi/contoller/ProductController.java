package com.reward.rewardapi.contoller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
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
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private PaymentService paymentService;
	
	static Integer rewardpoints=0;
	static Integer rewardpointsDay=0;
	
	@PostMapping("/createProduct")
	public ResponseEntity<?> createProduct(@Valid @RequestBody Product product, BindingResult bindingResult)
	{
		if(bindingResult.hasErrors())
		{
			 Map<String, String> errors = new HashMap<>();
        
       
        for (FieldError error : bindingResult.getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        
       
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
		}
        
        
		return productService.createProduct(product);
		
	}
	
	@GetMapping("/purchaseProduct/{cname}/{pname}")
	public ResponseEntity<PurchasedProduct> purchaseProduct(@PathVariable String cname, @PathVariable String pname)
	{
		
		System.out.println(cname+" "+pname);
		
		Customer customerObj=customerService.findCustomerByName(cname);
		
		Product productObj=productService.findProductByName(pname);
		
		rewardpoints = customerObj.getCrewardpoints() != 0?customerObj.getCrewardpoints():rewardpoints;
		rewardpointsDay = productObj.getEarnedPoints() != 0?productObj.getEarnedPoints():rewardpointsDay;
		
		if(productObj.getPprice() <= 50)
		{
			
		}
		else
		{
			rewardpoints= rewardpoints + (50 * 1);
			rewardpointsDay = (50 * 1);
		}
		
		
		
		if(productObj.getPprice() >= 100)
		{
			
			Integer amt=(int) (productObj.getPprice()-100);
			
			rewardpoints= rewardpoints + (2*amt);
			rewardpointsDay = rewardpointsDay+(2*amt);
		}
		
		customerObj.setCrewardpoints(rewardpoints);
		productObj.setEarnedPoints(rewardpointsDay);
		
		
		
		Customer updateCustomer= customerService.updateCutomerById(customerObj);
		
		Product updateProduct= productService.updateProductById(productObj,updateCustomer.getCid());
		
		Payment payment=new Payment();
		
		payment.setP_date(new Date());
		payment.setP_status("Paid");
		payment.setProduct(productObj);
		
		Payment paymentObj=paymentService.insertPayment(payment);
		
		
		PurchasedProduct purchasedProduct=new PurchasedProduct();
		
		purchasedProduct.setCustomerName(updateCustomer.getCname());
		purchasedProduct.setCustomerRewardPoints(updateCustomer.getCrewardpoints());
		purchasedProduct.setPaymentDate(paymentObj.getP_date());
		purchasedProduct.setPaymentStatus(paymentObj.getP_status());
		purchasedProduct.setProductName(updateProduct.getPname());
		purchasedProduct.setProductPrice(updateProduct.getPprice());
		
		
		return new ResponseEntity<PurchasedProduct>(purchasedProduct, HttpStatusCode.valueOf(200));
	}
	
	
	@GetMapping("/rewardpointsPerMonth/{cname}/{Sdate}/{Edate}")
	public ResponseEntity<PurchasedProductMonth> RewardsPerMonth(@PathVariable String cname,@PathVariable String Sdate, @PathVariable String Edate) throws ParseException
	{
		Customer customerObj=customerService.findCustomerByName(cname);
		
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		
		Date sdate=formatter.parse(Sdate);
		
		Date edate=formatter.parse(Edate);
		
		
		List<Product> productObj=productService.findProductByCustomerNameAndStartDateAndEndDate(customerObj,sdate,edate);
	
		PurchasedProductMonth purchasedProduct=new PurchasedProductMonth();
		if(productObj != null && customerObj != null)
		{
			
			
			purchasedProduct.setCustomerName(customerObj.getCname()!= null?customerObj.getCname():"");
			purchasedProduct.setCustomerRewardPoints(customerObj.getCrewardpoints());
			purchasedProduct.setProductList(productObj);
			
		}
		else
		{
			purchasedProduct.setCustomerName("");
			purchasedProduct.setCustomerRewardPoints(0);
		}
		
		return new ResponseEntity<PurchasedProductMonth>(purchasedProduct, HttpStatusCode.valueOf(200));
	
	}
}
