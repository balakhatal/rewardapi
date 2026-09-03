package com.reward.rewardapi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.reward.rewardapi.model.Customer;

@Repository
public interface CustomerDao extends JpaRepository<Customer, Integer> {

	@Query("SELECT c FROM Customer c WHERE c.cname = :cname")
	Customer findCustomerByName(String cname);

	Customer findCustomerByCid(Integer cid);

}
