package controller.customer;

import dto.CustomerDto;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import service.CustomerService;
import service.impl.CustomerServiceImpl;

public class CustomerPageController {
    CustomerService customerService = new CustomerServiceImpl();

    @FXML
    private TableView<?> tblCustomer;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullName;

    @FXML
    private TextField txtPhoneNumber;

    @FXML
    void btnAddOnAction(ActionEvent event) {
        CustomerDto customerDto = new CustomerDto();

        customerDto.setFullName(txtFullName.getText());
        customerDto.setEmail(txtEmail.getText());
        customerDto.setPhoneNumber(txtPhoneNumber.getText());
        customerDto.setAddress(txtAddress.getText());

        if (customerDto.getFullName() == null || customerDto.getFullName().trim().isEmpty() ||
                customerDto.getEmail() == null || customerDto.getEmail().trim().isEmpty() ||
        customerDto.getPhoneNumber() == null || customerDto.getPhoneNumber().trim().isEmpty()||
        customerDto.getAddress() == null || customerDto.getAddress().trim().isEmpty()){
            new Alert(Alert.AlertType.WARNING,"please fill all!!!").show();
        }
        try {
            boolean isAdd = customerService.addCustomer(customerDto);
            if (isAdd){
                new Alert(Alert.AlertType.CONFIRMATION,"added successfully!!!").show();
            }else {
                new Alert(Alert.AlertType.ERROR,"incorrect!!!").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR,"error!!!!").show();
        }

    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtFullName.clear();
        txtEmail.clear();
        txtPhoneNumber.clear();
        txtAddress.clear();
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {

    }

}
