package service.impl;

import dto.CustomerDto;
import entity.CustomerEntity;
import repository.CustomerRepository;
import service.CustomerService;

public class CustomerServiceImpl implements CustomerService {
    CustomerRepository customerRepository = new CustomerRepository();

    @Override
    public boolean addCustomer(CustomerDto customerDto) {
            CustomerEntity customerEntity = customerRepository.addCustomerToDb(customerDto);
        return customerEntity != null;
    }
}
