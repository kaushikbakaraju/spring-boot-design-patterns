package com.example.designpatterns.creational.builder.dao;

import com.example.designpatterns.creational.builder.model.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
    List<CustomerOrder> findByCustomerEmail(String email);
    List<CustomerOrder> findByStatus(String status);
}
