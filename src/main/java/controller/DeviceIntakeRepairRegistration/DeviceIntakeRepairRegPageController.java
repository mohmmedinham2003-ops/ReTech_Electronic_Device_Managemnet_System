package controller.DeviceIntakeRepairRegistration;

import controller.scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class DeviceIntakeRepairRegPageController {

    @FXML
    private ComboBox<?> cmbBrand;

    @FXML
    private ComboBox<?> cmbCustomerName;

    @FXML
    private ComboBox<?> cmbDeviceType;

    @FXML
    private DatePicker dtpCompletionDate;

    @FXML
    private DatePicker dtpRecievedDate;

    @FXML
    private TextArea txtRepairFault;

    @FXML
    private TextField txtRepairId;

    @FXML
    private TextField txtSerielNumber;

    @FXML
    private TextField txtServiceCharge;

    @FXML
    private TextField txtTechnician;

    @FXML
    void btnRegisterRepairOnAction(ActionEvent event) {

    }

    @FXML
    void btnAuoGenerateOnAction(ActionEvent event) {

    }

    @FXML
    void btnClearOnAction(ActionEvent event) {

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
