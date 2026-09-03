package com.reward.rewardapi.serviceimpl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import com.reward.rewardapi.dao.CustomerDao;
import com.reward.rewardapi.dao.PaymentDao;
import com.reward.rewardapi.dao.ProductDao;
import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Payment;
import com.reward.rewardapi.model.Product;
import com.reward.rewardapi.model.PurchasedProduct;
import com.reward.rewardapi.model.PurchasedProductMonth;
import com.reward.rewardapi.service.RewardService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.validation.Valid;

@Service
public class RewardServiceImpl implements RewardService {

	@Autowired
	private CustomerDao customerDao;

	@Autowired
	private ProductDao productDao;

	@Autowired
	private PaymentDao paymentDao;

	@PersistenceContext
	@Autowired
	private EntityManager entityManager;

	static Integer rewardpoints = 0;

	static Integer rewardpointsDay = 0;

	@Override
	public ResponseEntity<?> addCustomer(@Valid Customer customer, BindingResult bindingResult) {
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
	public ResponseEntity<?> createProduct(@Valid Product product, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {
			Map<String, String> errors = new HashMap<>();

			for (FieldError error : bindingResult.getFieldErrors()) {
				errors.put(error.getField(), error.getDefaultMessage());
			}

			return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
		}

		product.setEarnedPoints(0);
		Product productObj = productDao.save(product);

		return new ResponseEntity<Product>(productObj, HttpStatusCode.valueOf(201));
	}

	@Override
	public Customer findCustomerByName(String cname) {
		// TODO Auto-generated method stub
		return customerDao.findCustomerByName(cname);
	}

	@Override
	public Product findProductByName(String pname) {
		// TODO Auto-generated method stub
		return productDao.findProductByName(pname);
	}

	@Override
	public void calculateRewardPoints(Customer customerObj, Product productObj) {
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
	public Customer updateCutomerById(Customer customerObj) {
		// TODO Auto-generated method stub
		return customerDao.save(customerObj);
	}

	@Override
	public Product updateProductById(Product productObj, Integer cid) {
		// TODO Auto-generated method stub
		Customer cust = new Customer();
		cust.setCid(cid);
		productObj.setCustomer(cust);
		// TODO Auto-generated method stub
		return productDao.save(productObj);
	}

	@Override
	public Payment insertPayment(Product productObj) {
		// TODO Auto-generated method stub
		Payment payment = new Payment();

		payment.setP_date(new Date());
		payment.setP_status("Paid");
		payment.setProduct(productObj);
		// TODO Auto-generated method stub
		return paymentDao.save(payment);
	}

	@Override
	public PurchasedProduct addPurchaseProduct(Customer updateCustomer, Product updateProduct, Payment paymentObj) {
		// TODO Auto-generated method stub
		PurchasedProduct purchasedProduct = new PurchasedProduct();

		purchasedProduct.setCustomerName(updateCustomer.getCname());
		purchasedProduct.setCustomerRewardPoints(updateCustomer.getCrewardpoints());
		purchasedProduct.setPaymentDate(paymentObj.getP_date());
		purchasedProduct.setPaymentStatus(paymentObj.getP_status());
		purchasedProduct.setProductName(updateProduct.getPname());
		purchasedProduct.setProductPrice(updateProduct.getPprice());

		return purchasedProduct;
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

	@Override
	public List<Product> findProductByStartDateAndEndDate(HashMap<Integer, Date> parsedDate) {
		// TODO Auto-generated method stub
		Date startDate = parsedDate.get(1);
		Date endDate = parsedDate.get(2);

		String JPQL = "SELECT p FROM Product p where p.pdate >= :startDate and p.pdate <= :endDate";

		TypedQuery<Product> query = entityManager.createQuery(JPQL, Product.class);

		query.setParameter("startDate", startDate);
		query.setParameter("endDate", endDate);

		List<Product> productLists = query.getResultList();

		return productLists;
	}

	@Override
	public List<PurchasedProductMonth> addPurchasedProductMonth(List<Product> productObj) {
		// TODO Auto-generated method stub
		List<PurchasedProductMonth> purchasedProduct = new ArrayList<>();

		PurchasedProductMonth purchasedProductOne = null;

		SimpleDateFormat simpleDateFormatMonth, simpleDateFormatYear;
		simpleDateFormatMonth = new SimpleDateFormat("MMMM");
		simpleDateFormatYear = new SimpleDateFormat("YYYY");
		for (Product product : productObj) {
			Customer customer = customerDao.findCustomerByCid(product.getCustomer().getCid());
			purchasedProductOne = new PurchasedProductMonth();

			String monthDay = simpleDateFormatMonth.format(product.getPdate()).toLowerCase();

			String yearDay = simpleDateFormatYear.format(product.getPdate()).toLowerCase();

			purchasedProductOne.setCustomerEarnedPoints(product.getEarnedPoints());

			purchasedProductOne.setProductDate(product.getPdate());

			purchasedProductOne.setProductDescription(product.getPdesc());

			purchasedProductOne.setProductId(product.getPid());

			purchasedProductOne.setProductName(product.getPname());

			purchasedProductOne.setProductPrice(product.getPprice());

			purchasedProductOne.setProductQuantity(product.getPqty());

			purchasedProductOne.setProductMonth(monthDay);

			purchasedProductOne.setProductYear(yearDay);

			if (customer != null) {

				purchasedProductOne.setCustomerName(customer.getCname() != null ? customer.getCname() : "");
				purchasedProductOne.setCustomerTotalRewardPoints(customer.getCrewardpoints());

			} else {
				purchasedProductOne.setCustomerName("");
				purchasedProductOne.setCustomerTotalRewardPoints(0);
			}

			purchasedProduct.add(purchasedProductOne);

		}

		return purchasedProduct;
	}

}
