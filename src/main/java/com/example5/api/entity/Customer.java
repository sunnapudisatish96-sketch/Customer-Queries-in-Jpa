package com.example5.api.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NamedQuery(
    name = "Customer.findByName",
    query = "SELECT c FROM Customer c WHERE c.name = :name"
)
@NamedNativeQuery(
    name = "Customer.findByCity",
    query = "SELECT c.* FROM customer c JOIN address a ON c.id = a.customer_id WHERE a.city = :city",
    resultClass = Customer.class
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String name;
	private String email;
	@OneToMany(mappedBy="customer",cascade=CascadeType.ALL)
	private List<Address>addresses;
	
}

    