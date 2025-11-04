package com.foodretail.foodretail_backend.controller;

import com.foodretail.foodretail_backend.model.Customer;
import com.foodretail.foodretail_backend.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
//@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    // ✅ Register
    @PostMapping("/register")
    public Customer registerCustomer(@RequestBody Customer customer) {
        return customerService.registerCustomer(customer);
    }

    // ✅ Login
    @PostMapping("/login")
    public Customer loginCustomer(@RequestBody Customer loginRequest) {
        return customerService.loginCustomer(loginRequest.getEmail(), loginRequest.getPassword());
    }
}
