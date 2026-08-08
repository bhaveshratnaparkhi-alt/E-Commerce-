package com.study.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;


import com.study.ecommerce.entities.OrderItem;

public interface OrderitemRepository extends JpaRepository<OrderItem, Integer> {

}
