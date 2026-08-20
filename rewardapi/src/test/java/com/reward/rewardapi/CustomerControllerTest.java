package com.reward.rewardapi;

import static org.junit.Assert.assertNotNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.reward.rewardapi.dao.CustomerDao;
import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.service.CustomerService;
import com.reward.rewardapi.serviceimpl.CustomerServiceImpl;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class CustomerControllerTest {

	

	
	@Mock
    private RestTemplate restTemplate;
	
	        @InjectMocks
	private CustomerService customerService= new CustomerServiceImpl();
	        @Mock
	  private CustomerDao customerDao;
	        
	
	@Test
    public void createCustomer_Success() throws Exception {

		Customer customer=new Customer();
		customer.setCid(4);
		customer.setCname("Snehal");
		customer.setCrewardpoints(0);
		
		
	    Mockito.when(restTemplate.exchange("http://localhost:8080/addCustomer",
	            HttpMethod.POST,
	            null,
	            Customer.class)
	        ).thenReturn(new ResponseEntity(customer, HttpStatus.OK));
	    
	    
	    ResponseEntity<Customer> customerObj=customerService.addCustomer(customer);
	    
	   
	    
	    assertNotNull(customerObj);
	  
	    
    }
}
