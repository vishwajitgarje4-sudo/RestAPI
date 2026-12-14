package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.ProductDTO;
import com.entity.Product;
import com.service.ProductService;

@RestController
@RequestMapping("/productDetails")
public class ProductController {

	@Autowired
	private ProductService service;
	
	
	@PostMapping("/newProduct")
	public String addDetails(@RequestBody Product product) {
		
		return service.addProductDetails(product);
	}
	
	@GetMapping("/")
	public List<Product> getAllProductDetails() {
		
		return service.getAllProductDetails();
	}
	
	@GetMapping("/{id}")
	public Product getProductDetails(@PathVariable("id")int id) {
		
		return service.getProductDetails(id);
	}
	
	@PutMapping("/updateAllDetails/{id}")
	public String updateProductAllDetails(@PathVariable("id") int id ,@RequestBody Product product) {
		
		return service.updateAllData(id, product);
	}
	
	
	@PatchMapping("/updateFewDetails/{id}")
	public String  updateProductChunck(@PathVariable("id") int id ,@RequestBody ProductDTO dto) {
		
		return service.updateProductChunck(id, dto);
	}
	 
	@DeleteMapping("/deleteProductDetails/{id}")
	public String removeDelete(@PathVariable("id") int id) {
		
		return service.removeProduct(id);
	}
}
