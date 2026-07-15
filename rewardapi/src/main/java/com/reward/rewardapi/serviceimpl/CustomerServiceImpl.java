package com.reward.rewardapi.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.reward.rewardapi.dao.CustomerDao;
import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.service.CustomerService;

@Repository
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerDao customerDao;
	
	
	
	@Override
	public ResponseEntity<Customer> addCustomer(Customer customer) {
		// TODO Auto-generated method stub
		
		
		Customer customerObj=customerDao.save(customer);
		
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



	



	

}
