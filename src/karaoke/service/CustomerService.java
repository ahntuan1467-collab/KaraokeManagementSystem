package karaoke.service;

import karaoke.model.Customer;
import karaoke.util.ActionLogger;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private List<Customer> customers = new ArrayList<>();

    public void addCustomer(String username, Customer customer) {
        customers.add(customer);
        ActionLogger.log(username, "added customer \"" + customer.getName() + "\"");
    }

    public void deleteCustomer(String username, String customerName) {
        customers.removeIf(c -> c.getName().equalsIgnoreCase(customerName));
        ActionLogger.log(username, "deleted customer \"" + customerName + "\"");
    }

    public void updateCustomer(String username, Customer oldCustomer, Customer newCustomer) {
        customers.remove(oldCustomer);
        customers.add(newCustomer);
        ActionLogger.log(username, "updated customer \"" + oldCustomer.getName() + "\" to \"" + newCustomer.getName() + "\"");
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }
}
