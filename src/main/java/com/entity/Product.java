package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="Product_Details")
@Data
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name="P_ID")
	private int id;
	@Column(name="P_Name")
	private String name;
	@Column(name="P_Description")
	private String description;
	@Column(name="P_Price")
	private double price;
	@Column(name="P_Stock")
	private boolean inStock;
	
	public Product() {
		super();
	}

	public Product(String name, String description, double price, boolean inStock) {
		super();
		this.name = name;
		this.description = description;
		this.price = price;
		this.inStock = inStock;
	}
	
}
