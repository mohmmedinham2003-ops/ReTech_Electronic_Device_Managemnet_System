package repository;

import controller.db.HibernateUtil;
import dto.CustomerDto;
import entity.CustomerEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.HashMap;
import java.util.List;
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
        ObservableList<Map<String ,String >> customerList = FXCollections.observableArrayList();

        List<CustomerEntity> customerEntityList =
                session.createQuery("FROM CustomerEntity ORDER BY id ASC", CustomerEntity.class).list();

        for (CustomerEntity customer : customerEntityList){
            Map<String ,String> row = new HashMap<>();

            row.put("id",String.valueOf(customer.getId()));
            row.put("fullName",String.valueOf(customer.getFullName()));
            row.put("email",String.valueOf(customer.getEmail()));
            row.put("phoneNumber",String.valueOf(customer.getPhoneNumber()));
            row.put("address",String.valueOf(customer.getAddress()));

            customerList.add(row);
        }
        session.close();
        return customerList;
    }
}
