package com.reward.rewardapi.model;

import java.util.Date;

public class PurchasedProductMonth {

	private String customerName;

	private Integer customerTotalRewardPoints;

	private Integer productId;

	private String productName;

	private String productDescription;

	private Date productDate;

	private String productMonth;

	private String productYear;

	private Double productPrice;

	private Integer productQuantity;

	private Integer customerEarnedPoints;

	public PurchasedProductMonth() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PurchasedProductMonth(String customerName, Integer customerTotalRewardPoints, Integer productId,
			String productName, String productDescription, Date productDate, String productMonth, String productYear,
			Double productPrice, Integer productQuantity, Integer customerEarnedPoints) {
		super();
		this.customerName = customerName;
		this.customerTotalRewardPoints = customerTotalRewardPoints;
		this.productId = productId;
		this.productName = productName;
		this.productDescription = productDescription;
		this.productDate = productDate;
		this.productMonth = productMonth;
		this.productYear = productYear;
		this.productPrice = productPrice;
		this.productQuantity = productQuantity;
		this.customerEarnedPoints = customerEarnedPoints;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Integer getCustomerTotalRewardPoints() {
		return customerTotalRewardPoints;
	}

	public void setCustomerTotalRewardPoints(Integer customerTotalRewardPoints) {
		this.customerTotalRewardPoints = customerTotalRewardPoints;
	}

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public Date getProductDate() {
		return productDate;
	}

	public void setProductDate(Date productDate) {
		this.productDate = productDate;
	}

	public String getProductMonth() {
		return productMonth;
	}

	public void setProductMonth(String productMonth) {
		this.productMonth = productMonth;
	}

	public String getProductYear() {
		return productYear;
	}

	public void setProductYear(String productYear) {
		this.productYear = productYear;
	}

	public Double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

	public Integer getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(Integer productQuantity) {
		this.productQuantity = productQuantity;
	}

	public Integer getCustomerEarnedPoints() {
		return customerEarnedPoints;
	}

	public void setCustomerEarnedPoints(Integer customerEarnedPoints) {
		this.customerEarnedPoints = customerEarnedPoints;
	}

	@Override
	public String toString() {
		return "PurchasedProductMonth [customerName=" + customerName + ", customerTotalRewardPoints="
				+ customerTotalRewardPoints + ", productId=" + productId + ", productName=" + productName
				+ ", productDescription=" + productDescription + ", productDate=" + productDate + ", productMonth="
				+ productMonth + ", productYear=" + productYear + ", productPrice=" + productPrice
				+ ", productQuantity=" + productQuantity + ", customerEarnedPoints=" + customerEarnedPoints + "]";
	}

}
