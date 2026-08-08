package com.study.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.study.ecommerce.entities.Category;
import com.study.ecommerce.projection.CategoryProjection;
import java.util.List;



@RepositoryRestResource(path = "categories" ,excerptProjection = CategoryProjection.class)
@CrossOrigin
public interface CategoryRepository extends JpaRepository<Category, Integer> {
 List<Category>findByName(String name);
 List<Category>findByNameStartingWith(String name);
 List<Category>findByPricelessThan(Integer price);
 List<Category>findByPriceBetween(Integer startprice, Integer endprice);
 
}
