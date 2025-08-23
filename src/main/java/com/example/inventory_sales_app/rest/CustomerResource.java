package com.example.inventory_sales_app.rest;

import com.example.inventory_sales_app.domain.Customer;
import com.example.inventory_sales_app.errors.BadRequestException;
import com.example.inventory_sales_app.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/customers")
public class CustomerResource {

    private final CustomerRepository customerRepository;

    public CustomerResource(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/{id}")
    public Optional<Customer> getCustomer(@PathVariable("id") Long id) {
        return customerRepository.findById(id);
    }

    @GetMapping("/search")
    public List<Customer> searchCustomer(@RequestParam("query") String query) {
        if (query == null || query.isEmpty()) {
            return customerRepository.findAll();
        } else {
            return customerRepository.findAllByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query);
        }
    }

    @PostMapping
    public Customer createCustomer(@Valid @RequestBody Customer customer) {
        if (customerRepository.findOneByPrimaryEmailIgnoreCase(customer.getPrimaryEmail()).isPresent()) {
            throw new BadRequestException("Email already exists");
        }

        return customerRepository.save(customer);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable("id") Long id, @Valid @RequestBody Customer customer) {
        Optional<Customer> optCustomer = customerRepository.findById(id);
        if (optCustomer.isPresent()) {
            return customerRepository.save(customer);
        } else {
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable("id") Long id) {
        customerRepository.deleteById(id);
    }

}
