package com.example3.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example3.api.entity.Customer;
import com.example3.api.repository.CustomerRepository;

@RestController
@RequestMapping("/customers")

public class CustomerController {
	@Autowired
	private CustomerRepository customerRepo;
	@PostMapping
	public Customer saveCustomer(@RequestBody Customer customer) {
		if(customer.getAddresses()!=null) {
			customer.getAddresses().forEach(a->a.setCustomer(customer));
		}
			return customerRepo.save(customer);
		
	}
	@GetMapping("/by-name/{name}")
	public List<Customer>getByName(@PathVariable String name){
		return customerRepo.findByNameJPQL(name);
	}
	@GetMapping("/by-city/{city}")
	public List<Customer>getByCity(@PathVariable String city){
		return customerRepo.findByNativeCity(city);
	}
	@PutMapping("/{id}/email/{email}")
	public String updateEmail(
			@PathVariable Long id,
			@PathVariable String  email) {
		int rows=customerRepo.updateEmail(email, id);
		return rows> 0 ?"Email Updated": "Updated Failed";
	}
	
	@DeleteMapping("/by-name/{name}")
	public String deleteCustomer(@PathVariable String name) {
		int rows= customerRepo.deleteByName(name);
		return rows>0 ?" Deleted Successfully": "Delete Failed";
	}
	

}
