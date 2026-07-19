package com.order_management.product_service.Entitys;

import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
//import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;

@Entity
@Table(name = "Products")
public class Products {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ID;
	private String name;
	private double price;
	public Long getID() {
		return ID;
	}
	public void setID(Long iD) {
		ID = iD;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	

}
