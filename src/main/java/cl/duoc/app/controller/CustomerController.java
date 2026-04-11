package cl.duoc.app.controller;

import cl.duoc.app.model.Customer;
import cl.duoc.app.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @GetMapping("/customer")
    public Customer getCustomer () {
        Customer customer = new Customer(1, "Pepe", "pepe@mail.com");

        return customer;
    }

    @GetMapping("/customers")
    public List<Customer> getCustomers () {
        return  customerService.getCustomers();
    }

}
