package com.study.ecommerce.services;

import java.util.List;



import com.study.ecommerce.dtos.ProductDto;

public interface ProductService {
  ProductDto addProduct(ProductDto productDto);
  List<ProductDto> getAllProductDtos();
  ProductDto getProductById(Integer Id);
  ProductDto updateProductDto(Integer id,ProductDto productDto);
   void deleteProduct(Integer id);
}
