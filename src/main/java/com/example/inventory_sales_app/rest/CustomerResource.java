package com.example.inventory_sales_app.rest;

import com.example.inventory_sales_app.domain.Customer;
import com.example.inventory_sales_app.repository.CustomerRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class CustomerResource {

    private final CustomerRepository customerRepository;

    public CustomerResource(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/api/customers")
    public List<Customer> getCustomers() {
        return customerRepository.findAll();
    }

    @GetMapping("/api/customers/{id}")
    public Optional<Customer> getCustomer(@PathVariable("id") Long id) {
        return customerRepository.findById(id);
    }

    @GetMapping("/api/customers/search")
    public List<Customer> searchCustomer(@RequestParam("query") String query) {
        return customerRepository.findByFirstNameOrLastNameIgnoreCase(query, query);
    }

    @PostMapping("/api/customers")
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerRepository.save(customer);
    }

    @PutMapping("/api/customers/{id}")
    public Customer updateCustomer(@PathVariable("id") Long id, @RequestBody Customer customer) {
        Optional<Customer> optCustomer = customerRepository.findById(id);
        if (optCustomer.isPresent()) {
            return customerRepository.save(customer);
        } else {
            return null;
        }
    }

    @DeleteMapping("/api/customers/{id}")
    public void deleteCustomer(@PathVariable("id") Long id) {
        customerRepository.deleteById(id);
    }

}
