package controller.DeviceIntakeRepairRegistration;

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
    private ComboBox<?> cmbStatus;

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
    void btnClearOnAction(ActionEvent event) {

    }

    @FXML
    void btnRegisterRepairOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {

    }

}
