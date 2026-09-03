package com.reward.rewardapi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Product;
import com.reward.rewardapi.model.PurchasedProduct;
import com.reward.rewardapi.model.PurchasedProductMonth;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = RewardapiApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RewardControllerTest {

	@LocalServerPort
	private int port;

	TestRestTemplate restTemplate = new TestRestTemplate();

	HttpHeaders headers = new HttpHeaders();

	@Test
	public void testCreateCustomerSuccess() throws JSONException {
		Customer cust = new Customer();
		cust.setCid(3152);
		cust.setCname("shital");
		cust.setCrewardpoints(0);
		HttpEntity<?> customer = new HttpEntity<>(cust, headers);

		ResponseEntity<Customer> response = restTemplate.exchange(createURLWithPort("/addCustomer"), HttpMethod.POST,
				customer, Customer.class);

		assertEquals(3152, response.getBody().getCid());
		assertEquals("shital", response.getBody().getCname());
		assertEquals(0, response.getBody().getCrewardpoints());
	}

	@Test
	public void testCreateProductSuccess() throws JSONException, ParseException {

		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

		Date productDate = formatter.parse("2026-08-22T00:00:00.000+00:00");

		Product prod = new Product();
		prod.setPid(1552);
		prod.setPname("Garments");
		prod.setPdesc("Raymonds Garments");
		prod.setPdate(productDate);
		prod.setPprice(245.0);
		prod.setPqty(1);
		prod.setEarnedPoints(0);

		HttpEntity<?> product = new HttpEntity<>(prod, headers);

		ResponseEntity<Product> response = restTemplate.exchange(createURLWithPort("/createProduct"), HttpMethod.POST,
				product, Product.class);

		assertEquals(1552, response.getBody().getPid());
		assertEquals("Garments", response.getBody().getPname());
		assertEquals("Raymonds Garments", response.getBody().getPdesc());
		assertEquals(productDate, response.getBody().getPdate());
		assertEquals(245.0, response.getBody().getPprice());
		assertEquals(1, response.getBody().getPqty());
		assertEquals(0, response.getBody().getEarnedPoints());
	}

	@Test
	public void testPurchaseProductSuccess() throws JSONException, ParseException {

		PurchasedProduct prod = new PurchasedProduct();
		prod.setCustomerName("pankaj");
		prod.setPaymentStatus("Paid");
		prod.setProductName("Garments");

		HttpEntity<?> product = new HttpEntity<>(prod, headers);

		ResponseEntity<PurchasedProduct> response = restTemplate.exchange(
				createURLWithPort("/purchaseProduct/pankaj/Garments"), HttpMethod.GET, product, PurchasedProduct.class);

		assertEquals("pankaj", response.getBody().getCustomerName());
		assertEquals("Paid", response.getBody().getPaymentStatus());
		assertEquals("Garments", response.getBody().getProductName());

	}

	@Test
	public void testRewardPointsSuccess() throws JSONException, ParseException {

		PurchasedProductMonth prod = new PurchasedProductMonth();

		prod.setCustomerName("pankaj");

		HttpEntity<?> product = new HttpEntity<>(prod, headers);

		ResponseEntity<PurchasedProductMonth> response = restTemplate.exchange(
				createURLWithPort("/rewardpointsPerMonth/2026-07-21/2026-08-26"), HttpMethod.GET, product,
				PurchasedProductMonth.class);

		assertEquals(prod.getCustomerName(), response.getBody().getCustomerName());

	}

	private String createURLWithPort(String uri) {
		// TODO Auto-generated method stub
		return "http://localhost:" + port + uri;
	}
}
