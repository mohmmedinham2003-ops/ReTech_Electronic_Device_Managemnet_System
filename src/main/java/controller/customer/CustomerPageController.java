package controller.customer;

import dto.CustomerDto;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import service.CustomerService;
import service.impl.CustomerServiceImpl;

import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class CustomerPageController implements Initializable {
    CustomerService customerService = new CustomerServiceImpl();

    @FXML
    private TableColumn<Map<String, String>,String> colAddress;

    @FXML
    private TableColumn<Map<String, String>,String> colCustomerId;

    @FXML
    private TableColumn<Map<String, String>,String> colEmail;

    @FXML
    private TableColumn<Map<String, String>,String> colFullName;

    @FXML
    private TableColumn<Map<String, String>,String> colPhoneNumber;

    @FXML
    private TableView<Map<String, String>> tblCustomer;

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

    public void initializableColumn(){
        colCustomerId.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getOrDefault("id","")));
        colFullName.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getOrDefault("fullName","")));
        colEmail.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getOrDefault("email","")));
        colPhoneNumber.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getOrDefault("phoneNumber","")));
        colAddress.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getOrDefault("address","")));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initializableColumn();
        tblCustomer.setItems(customerService.loadtoTable());

        tblCustomer.getSelectionModel().selectedItemProperty().addListener((
                observable,oldValue,newValue) -> {
                    if (newValue != null){
                        txtFullName.setText(newValue.get("fullName"));
                        txtEmail.setText(newValue.get("email"));
                        txtPhoneNumber.setText(newValue.get("phoneNumber"));
                        txtAddress.setText(newValue.get("address"));
                    }
                });
    }

    @FXML
    void btnAddCustomerOnAction(ActionEvent event) {

    }
    @FXML
    void btnDeviceIntakeAndRegisterOnAction(ActionEvent event) {

    }

    @FXML
    void btnFinalReportOnAction(ActionEvent event) {

    }

    @FXML
    void btnHomeOnAction(ActionEvent event) {

    }

    @FXML
    void btnInvoiceAndPayamentOnAction(ActionEvent event) {

    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {

    }

    @FXML
    void btnRepairHistoryOnAction(ActionEvent event) {

    }

    @FXML
    void btnRepairManagementOnAction(ActionEvent event) {

    }

    @FXML
    void btnRepairPartsAllocationOnAction(ActionEvent event) {

    }

    @FXML
    void btnSparepartsManagementOnAction(ActionEvent event) {

    }

}
