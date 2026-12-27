package com.Barad.Module;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity(name = "orders")
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)   //automatically generates unique primary key values using the database auto-increment feature.
	Long id ; 
	
	@Column(unique = true)
	private String orderId ;
	private String custemoerName;
	private String emailString ;
	private String  statu;
	LocalDate orderDataDate;
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
	List<OrderItem> items;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getCustemoerName() {
		return custemoerName;
	}

	public void setCustemoerName(String custemoerName) {
		this.custemoerName = custemoerName;
	}

	public String getEmailString() {
		return emailString;
	}

	public void setEmailString(String emailString) {
		this.emailString = emailString;
	}

	public String getStatu() {
		return statu;
	}

	public void setStatu(String statu) {
		this.statu = statu;
	}

	public LocalDate getOrderDataDate() {
		return orderDataDate;
	}

	public void setOrderDataDate(LocalDate orderDataDate) {
		this.orderDataDate = orderDataDate;
	}

	public List<OrderItem> getItems() {
		return items;
	}

	public void setItems(List<OrderItem> items) {
		this.items = items;
	}
	
}
