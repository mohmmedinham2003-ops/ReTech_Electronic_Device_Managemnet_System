package repository;

import controller.db.HibernateUtil;
import dto.CustomerDto;
import entity.CustomerEntity;
import javafx.collections.ObservableList;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Map;

public class CustomerRepository {
    Session session = HibernateUtil.getSession();
    public CustomerEntity addCustomerToDb(CustomerDto customerDto) {
        Transaction transaction = session.beginTransaction();

        CustomerEntity customerEntity = new CustomerEntity();

        customerEntity.setFullName(customerDto.getFullName());
        customerEntity.setEmail(customerDto.getEmail());
        customerEntity.setPhoneNumber(customerDto.getPhoneNumber());
        customerEntity.setAddress(customerDto.getAddress());

        session.persist(customerEntity);

        transaction.commit();

        return customerEntity;
    }

    public ObservableList<Map<String, String>> loadCusToTable() {

    }
}
