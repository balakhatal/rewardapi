package com.reward.rewardapi.serviceimpl;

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
import org.springframework.stereotype.Repository;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import com.reward.rewardapi.dao.ProductDao;
import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Payment;
import com.reward.rewardapi.model.Product;
import com.reward.rewardapi.model.ProductList;
import com.reward.rewardapi.model.PurchasedProduct;
import com.reward.rewardapi.model.PurchasedProductMonth;
import com.reward.rewardapi.service.ProductService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductDao productDao;

	@PersistenceContext
	@Autowired
	private EntityManager entityManager;

	@Override
	public ResponseEntity<?> createProduct(Product product, BindingResult bindingResult) {
		// TODO Auto-generated method stub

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
	public Product findProductByName(String pname) {
		// TODO Auto-generated method stub
		return productDao.findProductByName(pname);
	}

	@Override
	public Product updateProductById(Product productObj, Integer cid) {

		Customer cust = new Customer();
		cust.setCid(cid);
		productObj.setCustomer(cust);
		// TODO Auto-generated method stub
		return productDao.save(productObj);
	}

	@Override
	public List<Product> findProductByCustomerNameAndStartDateAndEndDate(Customer customerObj,
			HashMap<Integer, Date> parsedDate) {
		// TODO Auto-generated method stub

		Date startDate = parsedDate.get(1);
		Date endDate = parsedDate.get(2);

		String JPQL = "SELECT p FROM Product p where p.customer= :customerObj and p.pdate >= :startDate and p.pdate <= :endDate";

		TypedQuery<Product> query = entityManager.createQuery(JPQL, Product.class);

		query.setParameter("customerObj", customerObj);
		query.setParameter("startDate", startDate);
		query.setParameter("endDate", endDate);

		List<Product> productLists = query.getResultList();

		return productLists;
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
	public PurchasedProductMonth addPurchasedProductMonth(Customer customerObj, List<Product> productObj) {
		// TODO Auto-generated method stub
		PurchasedProductMonth purchasedProduct = new PurchasedProductMonth();

		List<ProductList> productLists = new ArrayList<>();
		SimpleDateFormat simpleDateFormatMonth, simpleDateFormatYear;
		simpleDateFormatMonth = new SimpleDateFormat("MMMM");
		simpleDateFormatYear = new SimpleDateFormat("YYYY");
		for (Product product : productObj) {
			ProductList productList = new ProductList();

			String monthDay = simpleDateFormatMonth.format(product.getPdate()).toLowerCase();

			String yearDay = simpleDateFormatYear.format(product.getPdate()).toLowerCase();

			productList.setCustomerEarnedPoints(product.getEarnedPoints());

			productList.setProductDate(product.getPdate());

			productList.setProductDescription(product.getPdesc());

			productList.setProductId(product.getPid());

			productList.setProductName(product.getPname());

			productList.setProductPrice(product.getPprice());

			productList.setProductQuantity(product.getPqty());

			productList.setProductMonth(monthDay);

			productList.setProductYear(yearDay);

			productLists.add(productList);
		}

		if (productObj != null && customerObj != null) {

			purchasedProduct.setCustomerName(customerObj.getCname() != null ? customerObj.getCname() : "");
			purchasedProduct.setCustomerTotalRewardPoints(customerObj.getCrewardpoints());
			purchasedProduct.setProductList(productLists);

		} else {
			purchasedProduct.setCustomerName("");
			purchasedProduct.setCustomerTotalRewardPoints(0);
		}

		return purchasedProduct;
	}

}
