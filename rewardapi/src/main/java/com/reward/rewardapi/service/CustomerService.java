package com.reward.rewardapi.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.reward.rewardapi.model.Customer;

@Service
public interface CustomerService {

	ResponseEntity<Customer> addCustomer(Customer customer);

	Customer findCustomerByName(String cname);

	Customer updateCutomerById(Customer customerObj);

}
