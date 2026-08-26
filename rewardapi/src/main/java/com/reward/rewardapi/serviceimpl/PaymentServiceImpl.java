package com.reward.rewardapi.serviceimpl;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reward.rewardapi.dao.PaymentDao;
import com.reward.rewardapi.model.Payment;
import com.reward.rewardapi.model.Product;
import com.reward.rewardapi.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

	@Autowired
	private PaymentDao paymentDao;

	@Override
	public Payment insertPayment(Product productObj) {

		Payment payment = new Payment();

		payment.setP_date(new Date());
		payment.setP_status("Paid");
		payment.setProduct(productObj);
		// TODO Auto-generated method stub
		return paymentDao.save(payment);
	}

}
