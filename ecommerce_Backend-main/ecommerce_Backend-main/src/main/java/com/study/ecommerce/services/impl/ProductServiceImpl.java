package com.study.ecommerce.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.study.ecommerce.dtos.ProductDto;
import com.study.ecommerce.entities.Product;
import com.study.ecommerce.repositories.ProductRepository;
import com.study.ecommerce.services.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private ProductRepository productRepository;

	@Override
	public ProductDto addProduct(ProductDto productDto) {
//		MAP METHOD WILL HELP YOU CONVERT DTO TO ENTITY
		Product product = modelMapper.map(productDto, Product.class);
//		SAVE METHOD WILL ADD OBJECT INTO THE TABLE
		Product saveProduct = productRepository.save(product);
		return modelMapper.map(saveProduct, ProductDto.class);
	}

	@Override
	public Page<ProductDto> getAllProductPage(Pageable pageable) {
//		findAll returns all products from products table
	     Page<Product> products = productRepository.findAll(pageable);
	     
//	     Conversion of entity list to dto list
	     Page<ProductDto> productDtoList = products
	     .map((p)->modelMapper.map(p, ProductDto.class));
	     
		return productDtoList;
	} 

	@Override
	public ProductDto getProductById(Integer id) {
		
		Product product = productRepository.findById(id)
		.orElseThrow(()->new RuntimeException("Id not found"));
		
		return modelMapper.map(product, ProductDto.class);
	}

	@Override
	public ProductDto updateProductDto(Integer id, ProductDto productDto) {
		
		Product product = productRepository.findById(id)
		.orElseThrow(()->new RuntimeException("Id not found"));
		
		product.setName(productDto.getName());
		product.setDescription(productDto.getDescription());
		product.setPrice(productDto.getPrice());
		product.setImageUrl(productDto.getImageUrl());
		
		Product updatedProduct = productRepository.save(product);
		
		return modelMapper.map(updatedProduct, ProductDto.class);
	}

	@Override
	public void deleteProduct(Integer id) {
		Product product = productRepository.findById(id)
		.orElseThrow(()->new RuntimeException("Id not found"));
		
		productRepository.delete(product);
		
	}
	
	

}