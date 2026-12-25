package controller.reportPage;

import controller.scene.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ReportPageController {

    @FXML
    private BarChart<?, ?> barChartepairCount;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colStock;

    @FXML
    private DatePicker dtpFromDate;

    @FXML
    private DatePicker dtpToDate;

    @FXML
    private Label lblCompletedRpairCount;

    @FXML
    private Label lblTotalRevenue;

    @FXML
    private TableView<?> tblLowtockSpare;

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

    @FXML
    void btnViewDetailOnAction(ActionEvent event) {

    }

}
