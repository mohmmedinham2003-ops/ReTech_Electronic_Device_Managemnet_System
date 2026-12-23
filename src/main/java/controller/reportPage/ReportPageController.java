package controller.reportPage;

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
    void btniewetailOnAction(ActionEvent event) {

    }

}
