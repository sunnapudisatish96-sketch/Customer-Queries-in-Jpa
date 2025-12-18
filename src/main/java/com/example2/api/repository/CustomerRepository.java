package com.example2.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example2.api.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	@Query("SELECT c FROM Customer c WHERE c.name= :name")
	List<Customer> findByNameJPQL(@Param("name") String name);

	@Query(value = "SELECT c.* FROM customer c JOIN address a ON c.id = a.customer_id WHERE a.city = :city", nativeQuery = true)

	List<Customer>findByNativeCity(@Param("city")String city);
}
