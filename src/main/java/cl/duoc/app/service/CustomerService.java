package cl.duoc.app.service;

import cl.duoc.app.model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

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

    public Customer getCustomer () {
        Customer customer = new Customer(1, "1-1", "Juan 1");

        return customer;
    }

    public Customer getCustomerById (int id) {
        if (id == 1) {
            return new Customer(1, "1-1", "Juan 1");
        } else if (id == 2) {
            return new Customer(2, "1-2", "Juan 2");
        } else {
            return null;
        }
    }

}
