package com.app.entity;


import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class OrderEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@ManyToOne
	@JoinColumn(name = "Buyer_id")
	private UserEntity Buyer;
	
	private double TotalAmount;
	
	private LocalDateTime orderDate;
	
	 @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
	 private List<OrderItem> orderItems;

	 public OrderEntity(long id, UserEntity buyer, double totalAmount, LocalDateTime orderDate,
			List<OrderItem> orderItems) {
		super();
		this.id = id;
		Buyer = buyer;
		TotalAmount = totalAmount;
		this.orderDate = orderDate;
		this.orderItems = orderItems;
	 }

	 public OrderEntity() {
		super();
	 }

	 public long getId() {
		 return id;
	 }

	 public void setId(long id) {
		 this.id = id;
	 }

	 public UserEntity getBuyer() {
		 return Buyer;
	 }

	 public void setBuyer(UserEntity buyer) {
		 Buyer = buyer;
	 }

	 public double getTotalAmount() {
		 return TotalAmount;
	 }

	 public void setTotalAmount(double totalAmount) {
		 TotalAmount = totalAmount;
	 }

	 public LocalDateTime getOrderDate() {
		 return orderDate;
	 }

	 public void setOrderDate(LocalDateTime orderDate) {
		 this.orderDate = orderDate;
	 }

	 public List<OrderItem> getOrderItems() {
		 return orderItems;
	 }

	 public void setOrderItems(List<OrderItem> orderItems) {
		 this.orderItems = orderItems;
	 }

	 @Override
	 public String toString() {
		return "OrderEntity [id=" + id + ", Buyer=" + Buyer + ", TotalAmount=" + TotalAmount + ", orderDate="
				+ orderDate + ", orderItems=" + orderItems + "]";
	 }
	 
	 

}
