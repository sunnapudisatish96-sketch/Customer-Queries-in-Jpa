package com.example5.api.entity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example5.api.entity.Customer;
import com.example5.api.repository.CustomerRepository;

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
		return customerRepo.findByName(name);
	}
	@GetMapping("/by-city/{city}")
	public List<Customer>getByCity(@PathVariable String city){
		return customerRepo.findByCity(city);
	}
	

}
