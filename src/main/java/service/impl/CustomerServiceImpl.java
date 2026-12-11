package service.impl;

import dto.CustomerDto;
import repository.CustomerRepository;
import service.CustomerService;

public class CustomerServiceImpl implements CustomerService {
    CustomerRepository customerRepository = new CustomerRepository();

    @Override
    public boolean addCustomer(CustomerDto customerDto) {

        return false;
    }
}
