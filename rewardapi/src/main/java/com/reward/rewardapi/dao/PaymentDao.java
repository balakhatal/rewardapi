package com.reward.rewardapi.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reward.rewardapi.model.Payment;

@Repository
public interface PaymentDao extends JpaRepository<Payment, Integer> {

}
