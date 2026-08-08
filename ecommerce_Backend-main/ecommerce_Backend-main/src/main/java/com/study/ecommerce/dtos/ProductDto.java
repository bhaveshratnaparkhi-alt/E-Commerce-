package com.study.ecommerce.dtos;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.study.ecommerce.entities.Category;

import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
	
	
private Integer id;
@NotNull
@NotBlank
private String name;	

@NotNull
@NotBlank(message = "Description cannot be blank")
private String description;

@Min(500)
	private Integer price;


private Category category;

private String imageUrl;
}
