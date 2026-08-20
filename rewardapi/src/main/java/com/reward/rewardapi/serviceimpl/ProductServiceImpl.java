package com.reward.rewardapi.serviceimpl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.reward.rewardapi.dao.ProductDao;
import com.reward.rewardapi.model.Customer;
import com.reward.rewardapi.model.Product;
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
	public ResponseEntity<Product> createProduct(Product product) {
		// TODO Auto-generated method stub
		
		Product productObj=productDao.save(product);
		
		return new ResponseEntity<Product>(productObj, HttpStatusCode.valueOf(201));
	}


	@Override
	public Product findProductByName(String pname) {
		// TODO Auto-generated method stub
		return productDao.findProductByName(pname);
	}


	@Override
	public Product updateProductById(Product productObj, Integer cid) {
		
		Customer cust=new Customer();
		cust.setCid(cid);
		productObj.setCustomer(cust);
		// TODO Auto-generated method stub
		return productDao.save(productObj);
	}


	@Override
	public List<Product> findProductByCustomerNameAndStartDateAndEndDate(Customer customerObj, Date sdate, Date edate) {
		// TODO Auto-generated method stub

		String JPQL="SELECT p FROM Product p where p.customer= :customerObj and p.pdate >= :sdate and p.pdate <= :edate";
		
		TypedQuery<Product> query = entityManager.createQuery(JPQL,Product.class);
		
		query.setParameter("customerObj", customerObj);
		query.setParameter("sdate", sdate);
		query.setParameter("edate", edate);
		
		
		List<Product> productLists=query.getResultList();
		
	    return productLists;
	}

}
