package controller.invoiceAndPayment;

import controller.scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class InvoiceAndPaymentPageController {

    @FXML
    private ComboBox<?> cmbPayentMethod;

    @FXML
    private ComboBox<?> cmbRepairId;

    @FXML
    private TableColumn<?, ?> colCustomerName;

    @FXML
    private TableColumn<?, ?> colDevice;

    @FXML
    private TableColumn<?, ?> colRepairId;

    @FXML
    private TableColumn<?, ?> colTechnician;

    @FXML
    private Label lblChange;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblDevice;

    @FXML
    private Label lblInvoicenum;

    @FXML
    private Label lblPartsTotal;

    @FXML
    private Label lblPhoneNumber;

    @FXML
    private Label lblRepairid;

    @FXML
    private Label lblServiceChare;

    @FXML
    private Label lblTotalPrice;

    @FXML
    private TableView<?> tblInvoiceTable;

    @FXML
    private TextField txtAmountGiven;
    @FXML
    void btnxportPdfOnAction(ActionEvent event) {

    }

    @FXML
    void btnSavePaymentOnAction(ActionEvent event) {

    }

    @FXML
    void btnPrintInvoiceOnAction(ActionEvent event) {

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
