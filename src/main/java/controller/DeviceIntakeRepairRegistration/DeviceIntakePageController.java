package controller.DeviceIntakeRepairRegistration;

import controller.scene.SceneManager;
import dto.DeviceIntakeDto;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import service.DeviceIntakeService;
import service.impl.DeviceIntakeServiceImpl;

import java.net.URL;
import java.util.ResourceBundle;

public class DeviceIntakePageController implements Initializable {
    DeviceIntakeService deviceIntakeService = new DeviceIntakeServiceImpl();

    @FXML
    private ComboBox<String> cmbBrand;

    @FXML
    private ComboBox<String> cmbCustomerName;

    @FXML
    private ComboBox<String> cmbDeviceType;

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
        DeviceIntakeDto deviceIntakeDto = new DeviceIntakeDto();
        deviceIntakeDto.setRepairId(txtRepairId.getText());
        deviceIntakeDto.setCmbCustomerName(cmbCustomerName.getValue());
        deviceIntakeDto.setCmbDeviceType(cmbDeviceType.getValue());
        deviceIntakeDto.setCmbBrand(cmbBrand.getValue());
        deviceIntakeDto.setSerielNumber(txtSerielNumber.getText());
        deviceIntakeDto.setReportedFault(txtRepairFault.getText());
        deviceIntakeDto.setRecievedDate(dtpRecievedDate.getValue());
        deviceIntakeDto.setCompletionDate(dtpCompletionDate.getValue());
        deviceIntakeDto.setAssignedTechnician(txtTechnician.getText());
        deviceIntakeDto.setServiceCharge(txtServiceCharge.getText());

        if (deviceIntakeDto.getRepairId() == null || deviceIntakeDto.getRepairId().trim().isEmpty() ||
                deviceIntakeDto.getCmbCustomerName() == null || deviceIntakeDto.getCmbCustomerName().trim().isEmpty() ||
                deviceIntakeDto.getCmbDeviceType() == null || deviceIntakeDto.getCmbDeviceType().trim().isEmpty()||
                deviceIntakeDto.getCmbBrand() == null || deviceIntakeDto.getCmbBrand().trim().isEmpty()||
                deviceIntakeDto.getSerielNumber() == null || deviceIntakeDto.getSerielNumber().trim().isEmpty() ||
                deviceIntakeDto.getRecievedDate() == null || deviceIntakeDto.getReportedFault().trim().isEmpty() ||
                deviceIntakeDto.getRecievedDate() == null || deviceIntakeDto.getCompletionDate() == null ||
                deviceIntakeDto.getAssignedTechnician() == null || deviceIntakeDto.getAssignedTechnician().trim().isEmpty() ||
                deviceIntakeDto.getServiceCharge() == null || deviceIntakeDto.getServiceCharge().trim().isEmpty()
        ){
            new Alert(Alert.AlertType.WARNING,"Pla fill all the fields").show();
        }
        try {
            boolean isAdd = deviceIntakeService.AddDeviceRepair(deviceIntakeDto);

            if (isAdd){
                new Alert(Alert.AlertType.CONFIRMATION,"Added Successfully!!!").show();
            }else {
                new Alert(Alert.AlertType.ERROR,"Failed to add!!!").show();
            }

        } catch (RuntimeException e) {
            new Alert(Alert.AlertType.WARNING,"Something fishy!!!").show();        }

    }

    @FXML
    void btnAuoGenerateOnAction(ActionEvent event) {
       String repairId = deviceIntakeService.generateRepairId();
       txtRepairId.setText(repairId);
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtRepairId.clear();
        cmbCustomerName.setValue(null);
        cmbDeviceType.setValue(null);
        cmbBrand.setValue(null);
        txtSerielNumber.clear();
        txtRepairFault.clear();
        dtpRecievedDate.setValue(null);
        dtpCompletionDate.setValue(null);
        txtTechnician.clear();
        txtServiceCharge.clear();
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
    public void loadCustomer(){
        ObservableList<String> customer = deviceIntakeService.loadCustomer();
        cmbCustomerName.setItems(customer);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadCustomer();

        cmbDeviceType.getItems().addAll(
                "Laptop",
                "Desktop",
                "Mobile Phone",
                "Tablet",
                "Printer"
        );

        cmbBrand.getItems().addAll(
                "Apple",
                "Samsung",
                "Dell",
                "HP",
                "Lenovo",
                "Asus",
                "Acer",
                "MSI",
                "Huawei",
                "Xiaomi",
                "Oppo",
                "Vivo",
                "Sony",
                "Toshiba",
                "Microsoft"
        );
    }
}
