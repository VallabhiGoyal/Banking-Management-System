package repository;

import domain.Customer;

import java.util.*;

public class CustomerRepository {
    private final Map<String, Customer> customersByID = new HashMap<>();

    public Optional<Customer> findByEmail(String email){
        return customersByID.values()
                .stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customersByID.values());
    }

    public void save(Customer customer) {
        customersByID.put(customer.getId(), customer);
    }
}
