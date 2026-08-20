package com.reward.rewardapi.model;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="payment")
public class Payment implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer p_id;
	
	private Date p_date;
	
	private String p_status;
	
	@ManyToOne(fetch = FetchType.LAZY) 
	@JoinColumn(name = "pid")  
	private Product product;

	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Payment(Integer p_id, Date p_date, String p_status, Product product) {
		super();
		this.p_id = p_id;
		this.p_date = p_date;
		this.p_status = p_status;
		this.product = product;
	}

	public Integer getP_id() {
		return p_id;
	}

	public void setP_id(Integer p_id) {
		this.p_id = p_id;
	}

	public Date getP_date() {
		return p_date;
	}

	public void setP_date(Date p_date) {
		this.p_date = p_date;
	}

	public String getP_status() {
		return p_status;
	}

	public void setP_status(String p_status) {
		this.p_status = p_status;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	@Override
	public String toString() {
		return "Payment [p_id=" + p_id + ", p_date=" + p_date + ", p_status=" + p_status + ", product=" + product + "]";
	}
	
	
	
	
}
