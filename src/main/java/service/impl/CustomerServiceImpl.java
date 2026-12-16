package service.impl;

import dto.CustomerDto;
import entity.CustomerEntity;
import javafx.collections.ObservableList;
import repository.CustomerRepository;
import service.CustomerService;

import java.util.Map;

public class CustomerServiceImpl implements CustomerService {
    CustomerRepository customerRepository = new CustomerRepository();

    @Override
    public boolean addCustomer(CustomerDto customerDto) {
            CustomerEntity customerEntity = customerRepository.addCustomerToDb(customerDto);
        return customerEntity != null;
    }

    @Override
    public ObservableList<Map<String, String>> loadtoTable() {
        return customerRepository.loadCusToTable();
    }
}
