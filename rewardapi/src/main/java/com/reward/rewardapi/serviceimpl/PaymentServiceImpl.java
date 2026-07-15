package com.reward.rewardapi.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reward.rewardapi.dao.PaymentDao;
import com.reward.rewardapi.model.Payment;
import com.reward.rewardapi.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

	@Autowired
	private PaymentDao paymentDao;
	
	
	
	@Override
	public Payment insertPayment(Payment payment) {
		// TODO Auto-generated method stub
		return paymentDao.save(payment);
	}

}
