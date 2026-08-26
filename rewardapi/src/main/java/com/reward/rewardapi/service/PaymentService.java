package com.reward.rewardapi.service;

import com.reward.rewardapi.model.Payment;
import com.reward.rewardapi.model.Product;

public interface PaymentService {

	Payment insertPayment(Product productObj);

}
