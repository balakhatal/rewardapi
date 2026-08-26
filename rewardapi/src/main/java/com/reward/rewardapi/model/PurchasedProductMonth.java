package com.reward.rewardapi.model;

import java.util.List;

public class PurchasedProductMonth {

	private String customerName;

	private Integer customerTotalRewardPoints;

	private List<ProductList> productList;

	public PurchasedProductMonth() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PurchasedProductMonth(String customerName, Integer customerTotalRewardPoints,
			List<ProductList> productList) {
		super();
		this.customerName = customerName;
		this.customerTotalRewardPoints = customerTotalRewardPoints;
		this.productList = productList;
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

	public List<ProductList> getProductList() {
		return productList;
	}

	public void setProductList(List<ProductList> productList) {
		this.productList = productList;
	}

	@Override
	public String toString() {
		return "PurchasedProductMonth [customerName=" + customerName + ", customerTotalRewardPoints="
				+ customerTotalRewardPoints + ", productList=" + productList + "]";
	}

}
