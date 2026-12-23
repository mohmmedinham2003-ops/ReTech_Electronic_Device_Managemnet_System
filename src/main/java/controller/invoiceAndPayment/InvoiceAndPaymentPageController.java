package controller.invoiceAndPayment;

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
    void btnPrintInvoiceOnAction(ActionEvent event) {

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
    void btnSavePaymentOnAction(ActionEvent event) {

    }

    @FXML
    void btnSparepartsManagementOnAction(ActionEvent event) {

    }

    @FXML
    void btnxportPdfOnAction(ActionEvent event) {

    }

}
