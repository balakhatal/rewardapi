package com.reward.rewardapi.model;

import java.util.List;

public class PurchasedProductMonth {
	
    private String customerName;
	
	private Integer customerRewardPoints;

	private List<Product> productList;

	public PurchasedProductMonth() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PurchasedProductMonth(String customerName, Integer customerRewardPoints, List<Product> productList) {
		super();
		this.customerName = customerName;
		this.customerRewardPoints = customerRewardPoints;
		this.productList = productList;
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

	public List<Product> getProductList() {
		return productList;
	}

	public void setProductList(List<Product> productList) {
		this.productList = productList;
	}

	@Override
	public String toString() {
		return "PurchasedProductMonth [customerName=" + customerName + ", customerRewardPoints=" + customerRewardPoints
				+ ", productList=" + productList + "]";
	}
	
	
}
