package com.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {
	
	
	private String Pname;
	private String Pdescription;
	private double Pprice;
	private boolean PinStock;
	
	
	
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
