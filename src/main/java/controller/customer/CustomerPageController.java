package controller.customer;

import dto.CustomerDto;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CustomerPageController {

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
