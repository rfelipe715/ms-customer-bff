package cl.duoc.app.controller;

import cl.duoc.app.model.Customer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CustomerController {

    @GetMapping("/customer")
    public Customer getCustomer () {
        Customer customer = new Customer(1, "Pepe", "pepe@mail.com");

        return customer;
    }

    @GetMapping("/customers")
    public List<Customer> getCustomers () {

        List<Customer>  customerList = new ArrayList<>();

        Customer customer1 = new Customer(1, "1-1", "Juan 1");
        Customer customer2 = new Customer(2, "1-2", "Juan 2");
        Customer customer3 = new Customer(3, "1-3", "Juan 3");

        customerList.add(customer1);
        customerList.add(customer2);
        customerList.add(customer3);

        return  customerList;
    }

}
