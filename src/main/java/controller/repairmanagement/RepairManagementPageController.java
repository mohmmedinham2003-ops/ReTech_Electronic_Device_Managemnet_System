package controller.repairmanagement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class RepairManagementPageController {

    @FXML
    private Button btnSearch;

    @FXML
    private TableColumn<?, ?> colCompletionDate;

    @FXML
    private TableColumn<?, ?> colCustomerName;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colRevievedDate;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    private TableColumn<?, ?> colTechnician;

    @FXML
    private DatePicker dtpCompletionDate;

    @FXML
    private DatePicker dtpRecievedDate;

    @FXML
    private TableView<?> tblRepairManagement;

    @FXML
    private TextField txtCustomerName;

    @FXML
    private TextField txtDevice;

    @FXML
    private TextField txtSearch;

    @FXML
    private TextField txtTechnician;

    @FXML
    void btnDeleteOnAction(ActionEvent event) {

    }

    @FXML
    void btnSearchOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {

    }

}
