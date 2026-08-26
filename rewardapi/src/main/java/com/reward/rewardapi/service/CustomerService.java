package com.reward.rewardapi.service;

import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Product;

@Service
public interface CustomerService {

	ResponseEntity<?> addCustomer(Customer customer, BindingResult bindingResult);

	Customer findCustomerByName(String cname);

	Customer updateCutomerById(Customer customerObj);

	void calculateRewardPoints(Integer rewardpoints, Integer rewardpointsDay, Customer customerObj, Product productObj);

	HashMap<Integer, Date> parseDate(String sdate, String edate) throws ParseException;

}
