package com.example5.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.example5.api.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long>{
	List<Customer> findByName(@Param("name") String name);
	List<Customer> findByCity(@Param("city")String city);

}
