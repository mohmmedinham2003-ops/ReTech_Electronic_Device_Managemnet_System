package controller.repairmanagement;

import controller.scene.SceneManager;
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
    @FXML
    void btnAddCustomerOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/customer_page.fxml");
    }
    @FXML
    void btnDeviceIntakeAndRegisterOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/Device_Intake_Repair_Registration_Page.fxml");
    }

    @FXML
    void btnFinalReportOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/report_page.fxml");
    }

    @FXML
    void btnHomeOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/main_dashboard_page.fxml");
    }

    @FXML
    void btnInvoiceAndPayamentOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/invoice_and_payment_page.fxml");
    }

    @FXML
    void btnLogOutOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/login_page.fxml");
    }

    @FXML
    void btnRepairHistoryOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/repair_history_page.fxml");
    }

    @FXML
    void btnRepairManagementOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/repair_management_page.fxml");
    }

    @FXML
    void btnRepairPartsAllocationOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/repair_parts_allocation_page.fxml");
    }

    @FXML
    void btnSparepartsManagementOnAction(ActionEvent event) {
        SceneManager.switchPage("/view/spare_parts_management_page.fxml");
    }


}
