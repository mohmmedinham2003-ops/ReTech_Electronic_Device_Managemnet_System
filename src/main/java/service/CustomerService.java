package service;

import dto.CustomerDto;
import javafx.collections.ObservableList;

import java.util.Map;

public interface CustomerService {
    boolean addCustomer(CustomerDto customerDto);

    ObservableList<Map<String, String>> loadtoTable();
}
