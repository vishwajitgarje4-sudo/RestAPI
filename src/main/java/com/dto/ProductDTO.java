package com.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {
	
	
	private String name;
	private String description;
	private double price;
	private boolean inStock;
	
	
	
	public ProductDTO(String name) {
		super();
		this.name = name;
	}

	public ProductDTO(String description, double price, boolean inStock) {
		super();
		this.description = description;
		this.price = price;
		this.inStock = inStock;
	}

	public ProductDTO(boolean inStock) {
		super();
		this.inStock = inStock;
	}

	public ProductDTO(double price) {
		super();
		this.price = price;
	}

	public ProductDTO() {
		super();
	}
	
	

}
