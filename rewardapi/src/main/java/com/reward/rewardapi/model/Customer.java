package com.reward.rewardapi.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name="customer")
public class Customer implements Serializable {
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer cid;
	
	@NotNull
	@NotEmpty(message="customer name must be present")
	private String cname;
	
	@NotNull
	@PositiveOrZero(message = "The price must be zero or positive")
	private Integer crewardpoints;

	
	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Customer(Integer cid, String cname, Integer crewardpoints) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.crewardpoints = crewardpoints;
	}


	public Integer getCid() {
		return cid;
	}


	public void setCid(Integer cid) {
		this.cid = cid;
	}


	public String getCname() {
		return cname;
	}


	public void setCname(String cname) {
		this.cname = cname;
	}


	public Integer getCrewardpoints() {
		return crewardpoints;
	}


	public void setCrewardpoints(Integer crewardpoints) {
		this.crewardpoints = crewardpoints;
	}


	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", cname=" + cname + ", crewardpoints=" + crewardpoints + "]";
	}




	

}
