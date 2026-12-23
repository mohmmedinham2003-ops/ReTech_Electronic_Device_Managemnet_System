package controller.repairHistoryPage;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class RepairHistoryPageController {

    @FXML
    private ComboBox<?> cmbStatus;

    @FXML
    private TableColumn<?, ?> colCategory;

    @FXML
    private TableColumn<?, ?> colPartId;

    @FXML
    private TableColumn<?, ?> colPartName;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private AnchorPane dtpFromDate;

    @FXML
    private DatePicker dtpToDate;

    @FXML
    private TableView<?> tblRepairRecord;

    @FXML
    private TextField txtSearch;

    @FXML
    void btnSearchOnAction(ActionEvent event) {

    }

    @FXML
    void btnViewInvoice(ActionEvent event) {

    }

    @FXML
    void btniewetailOnAction(ActionEvent event) {

    }

}
