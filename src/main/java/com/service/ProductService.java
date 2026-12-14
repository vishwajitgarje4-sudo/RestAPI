package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dto.ProductDTO;
import com.entity.Product;
import com.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository repository;
	
	//Add Product
	public String  addProductDetails(Product product) {
		
		repository.save(product);
		
		return "Product details added successfully.";
	}
	
	//Get Details
	public Product getProductDetails(int id) {
		
		return repository.findById(id).get();
	}
	
	//Get ALL Product details
	public List<Product> getAllProductDetails() {
		
		return repository.findAll();
	}
	
	//update Whole Product details 
	public String updateAllData(int id,Product product) {
		
		Product productDetails = getProductDetails(id);
		
		if (productDetails!=null) {
			
			repository.save(product);
			
			return "Product all details updated";
			
		} 

			return "Product details not updated";
	  
	}
	
	//Product details in chunck
	public String updateProductChunck(int id,ProductDTO dto) {
		
		Product productDetails = getProductDetails(id);
		
		if (dto.getName()!=null) {
			productDetails.setName(dto.getName());
		}
		
		if (dto.getDescription()!=null) {
			productDetails.setDescription(dto.getDescription());
		}
		
		
		if (dto.getPrice()!=0.0) {
			productDetails.setPrice(dto.getPrice());
		}
		
		if (dto.isInStock()!=false) {
			productDetails.setInStock(dto.isInStock());
		}
		
		repository.save(productDetails);
		
		return "Details Updated";
		
	}
	
	// Remove the product details
	public String removeProduct(int id) {
		
		repository.deleteById(id);
		
		return "Product Deleted";
	}

}
