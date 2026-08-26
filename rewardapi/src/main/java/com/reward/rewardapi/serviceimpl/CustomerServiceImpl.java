package com.reward.rewardapi.serviceimpl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import com.reward.rewardapi.dao.CustomerDao;
import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Product;
import com.reward.rewardapi.service.CustomerService;

@Repository
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerDao customerDao;

	@Override
	public ResponseEntity<?> addCustomer(Customer customer, BindingResult bindingResult) {
		// TODO Auto-generated method stub

		if (bindingResult.hasErrors()) {
			Map<String, String> errors = new HashMap<>();

			for (FieldError error : bindingResult.getFieldErrors()) {
				errors.put(error.getField(), error.getDefaultMessage());
			}

			return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
		}

		Customer customerObj = customerDao.save(customer);

		return new ResponseEntity<Customer>(customerObj, HttpStatusCode.valueOf(200));
	}

	@Override
	public Customer findCustomerByName(String cname) {
		// TODO Auto-generated method stub
		return customerDao.findCustomerByName(cname);
	}

	@Override
	public Customer updateCutomerById(Customer customerObj) {
		// TODO Auto-generated method stub
		return customerDao.save(customerObj);
	}

	@Override
	public void calculateRewardPoints(Integer rewardpoints, Integer rewardpointsDay, Customer customerObj,
			Product productObj) {
		// TODO Auto-generated method stub
		rewardpoints = customerObj.getCrewardpoints() != 0 ? customerObj.getCrewardpoints() : rewardpoints;
		rewardpointsDay = productObj.getEarnedPoints() != 0 ? productObj.getEarnedPoints() : rewardpointsDay;

		if (productObj.getPprice() <= 50) {

		} else {
			rewardpoints = rewardpoints + (50 * 1);
			rewardpointsDay = (50 * 1);
		}

		if (productObj.getPprice() >= 100) {

			Integer amt = (int) (productObj.getPprice() - 100);

			rewardpoints = rewardpoints + (2 * amt);
			rewardpointsDay = rewardpointsDay + (2 * amt);
		}

		customerObj.setCrewardpoints(rewardpoints);
		productObj.setEarnedPoints(rewardpointsDay);
	}

	@Override
	public HashMap<Integer, Date> parseDate(String startDate, String endDate) throws ParseException {
		// TODO Auto-generated method stub

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

		Date sdate = formatter.parse(startDate);

		Date edate = formatter.parse(endDate);

		HashMap<Integer, Date> dateMap = new HashMap<>();
		dateMap.put(1, sdate);
		dateMap.put(2, edate);
		return dateMap;
	}

}
