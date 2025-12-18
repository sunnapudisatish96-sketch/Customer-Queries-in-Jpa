package com.example3.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example3.api.entity.Customer;

import jakarta.transaction.Transactional;

public interface CustomerRepository extends JpaRepository<Customer,Long>{
	@Query("SELECT c FROM Customer c WHERE c.name= :name")
	List<Customer>findByNameJPQL(@Param("name")String name);
	@Query
	(value="SELECT c.* FROM customer c JOIN address a ON c.id=a.customer_id WHERE a.city",nativeQuery=true)
	List<Customer>findByNativeCity(@Param("city")String city);
	@Modifying 
	@Transactional
	@Query("UPDATE Customer c SET c.email=:email WHERE c.id=:id")
	int updateEmail(@Param("email")String email,@Param("id")Long id);
	@Query("DELETE FROM Customer c WHERE c.name=:name")
	int deleteByName(@Param("name")String name);
}
//	@Query("SELECT c FROM Customer c WHERE c.name= :name")
//	List<Customer>findByNameJPQL(@Param("name")String name);
//	@Query(value="SELECT c.* FROM customer c JOIN address a ON c.id=a.customer_id WHERE a.city",nativeQuery=true)
//	List<Customer>findByNativeCity(@Param("city")String city);
//	@Modifying
//	@Transactional
//	@Query("UPDATE Customer c SET c.email= :email WHERE c.id=:id")
//	int updateEmail(@Param("email")String email,@Param("id")Long id);
//	@Modifying
//	@Transactional
//	@Query("DELETE FROM Customer c WHERE c.name= :name")
//	int deleteByName(@Param("name") String name);
//}

//	@Query("SELECT c FROM Customer c WHERE c.name= :name")
//	List<Customer>findByNameJPQL(@Param("name")String name);
//	
//@Query(value="SELECT c.* FROM customer c JOIN address a ON c.id=a.customer_id WHERE a.city= :city",nativeQuery=true)
//List<Customer>findByNativeCity(@Param("city")String city);
//
//@Modifying
//@Transactional
//@Query("UPDATE Customer c SET c.email= :email WHERE c.id= :id")
//int updateEmail(@Param("email")String email,@Param("id") Long id);
//
//@Modifying
//@Transactional
//@Query("DELETE FROM Customer c WHERE c.name= :name")
//int deleteByName(@Param("name") String name);
//
//}
