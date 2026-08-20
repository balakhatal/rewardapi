package com.reward.rewardapi.contoller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.service.CustomerService;

import jakarta.validation.Valid;

@RestController
public class CustomerController {

	@Autowired
	private CustomerService customerService;
	
	
	
	
	@PostMapping("/addCustomer")
	public ResponseEntity<?> addCustomer(@Valid @RequestBody Customer customer, BindingResult bindingResult)
	{
		
		if(bindingResult.hasErrors())
		{
			 Map<String, String> errors = new HashMap<>();
        
       
        for (FieldError error : bindingResult.getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        
       
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
		}
		
		
		
		return customerService.addCustomer(customer);
		
	}
	
}
