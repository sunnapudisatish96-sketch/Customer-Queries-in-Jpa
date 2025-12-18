package com.example2.api.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example2.api.entity.Customer;
import com.example2.api.repository.CustomerRepository;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerRepository customerRepo;

    public CustomerController(CustomerRepository customerRepo) {
        this.customerRepo = customerRepo;
    }

    @PostMapping
    public Customer saveCustomer(@RequestBody Customer customer) {

        if (customer.getAddresses() != null) {
            customer.getAddresses().forEach(a -> a.setCustomer(customer));
        }

        return customerRepo.save(customer);
    }

 
    @GetMapping("/by-name/{name}")
    public List<Customer> getByName(@PathVariable String name) {
        return customerRepo.findByNameJPQL(name);
    }

  
    @GetMapping("/by-city/{city}")
    public List<Customer> getByCity(@PathVariable String city) {
        return customerRepo.findByNativeCity(city);
    }
}
