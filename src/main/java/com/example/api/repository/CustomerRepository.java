package com.example.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.api.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

//    @Query("SELECT c FROM Customer c WHERE c.name = :name")
//    List<Customer> findByNameJPQL(@Param("name") String name);
//
//    @Query("SELECT DISTINCT c FROM Customer c JOIN c.addresses a WHERE a.city = :city")
//    List<Customer> findByCity(@Param("city") String city);
//}
//@Query("SELECT c FROM Customer c WHERE c.name= :name")
//List<Customer> findByNameJPQL(@Param("name")String name);
//@Query("SELECT DISTINCT c FROM Customer c JOIN c.addresses a WHERE a.city= :city")
//List<Customer> findByCity(@Param("city")String city);
//}
	@Query("SELECT c FROM Customer c WHERE c.name=:name")
	List<Customer>findByNameJPQL(@Param("name")String name);
	@Query("SELECT DISTINCT c FROM Customer c JOIN c.addresses a WHERE a.city=:city")
	List<Customer> findByCity(@Param("city") String city);
}
