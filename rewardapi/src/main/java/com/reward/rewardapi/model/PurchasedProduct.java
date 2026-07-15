package com.reward.rewardapi.model;

import java.util.Date;


public class PurchasedProduct {

	private String customerName;
	
	private Integer customerRewardPoints;
	
	private String productName;
	
	private Double productPrice;
	
    private Date paymentDate;
	
	private String paymentStatus;

	
	
	
	public PurchasedProduct() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PurchasedProduct(String customerName, Integer customerRewardPoints, String productName, Double productPrice,
			Date paymentDate, String paymentStatus) {
		super();
		this.customerName = customerName;
		this.customerRewardPoints = customerRewardPoints;
		this.productName = productName;
		this.productPrice = productPrice;
		this.paymentDate = paymentDate;
		this.paymentStatus = paymentStatus;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Integer getCustomerRewardPoints() {
		return customerRewardPoints;
	}

	public void setCustomerRewardPoints(Integer customerRewardPoints) {
		this.customerRewardPoints = customerRewardPoints;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	@Override
	public String toString() {
		return "PurchasedProduct [customerName=" + customerName + ", customerRewardPoints=" + customerRewardPoints
				+ ", productName=" + productName + ", productPrice=" + productPrice + ", paymentDate=" + paymentDate
				+ ", paymentStatus=" + paymentStatus + "]";
	}
	
	
	
	
}
