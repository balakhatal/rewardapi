package com.reward.rewardapi.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="product")
public class Product implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer pid;
	
	@NotEmpty(message="product name should present")
	private String pname;
	
	@NotNull
	private String pdesc;
	
	@NotNull
	private Date pdate;
	

	@NotNull
	private Double pprice;
	
	@NotNull
	private Integer pqty;
	
	 @JsonIgnore
	 @ManyToOne(fetch = FetchType.LAZY) 
	 @JoinColumn(name = "cid")  
	 private Customer customer;
 	
	 private Integer earnedPoints;


	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Product(Integer pid, String pname, String pdesc, Date pdate, Double pprice, Integer pqty, Customer customer,
			Integer earnedPoints) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.pdesc = pdesc;
		this.pdate = pdate;
		this.pprice = pprice;
		this.pqty = pqty;
		this.customer = customer;
		this.earnedPoints = earnedPoints;
	}


	public Integer getPid() {
		return pid;
	}


	public void setPid(Integer pid) {
		this.pid = pid;
	}


	public String getPname() {
		return pname;
	}


	public void setPname(String pname) {
		this.pname = pname;
	}


	public String getPdesc() {
		return pdesc;
	}


	public void setPdesc(String pdesc) {
		this.pdesc = pdesc;
	}


	public Date getPdate() {
		return pdate;
	}


	public void setPdate(Date pdate) {
		this.pdate = pdate;
	}


	public Double getPprice() {
		return pprice;
	}


	public void setPprice(Double pprice) {
		this.pprice = pprice;
	}


	public Integer getPqty() {
		return pqty;
	}


	public void setPqty(Integer pqty) {
		this.pqty = pqty;
	}


	public Customer getCustomer() {
		return customer;
	}


	public void setCustomer(Customer customer) {
		this.customer = customer;
	}


	public Integer getEarnedPoints() {
		return earnedPoints;
	}


	public void setEarnedPoints(Integer earnedPoints) {
		this.earnedPoints = earnedPoints;
	}


	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pname=" + pname + ", pdesc=" + pdesc + ", pdate=" + pdate + ", pprice="
				+ pprice + ", pqty=" + pqty + ", customer=" + customer + ", earnedPoints=" + earnedPoints + "]";
	}

    

	

	
	
}
