package controller.login;

import dto.LoginDto;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import service.LoginService;
import service.impl.LoginServiceImpl;

public class LoginPageController {
    LoginService loginService = new LoginServiceImpl();
    @FXML
    private Button btnClear;

    @FXML
    private Button btnLogIn;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUserName;

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtUserName.clear();
        txtPassword.clear();
    }

    @FXML
    void btnLoginOnAction(ActionEvent event) {
        LoginDto loginDto = new LoginDto();
        loginDto.setUserName(txtUserName.getText());
        loginDto.setPassword(txtPassword.getText());

        if(loginDto.getUserName() == null || loginDto.getPassword() == null){
            new Alert(Alert.AlertType.WARNING,"pls fill the fields").show();
        }
        try{
            boolean isAdd = loginService.loginUser(loginDto);
            if(isAdd){
                new Alert(Alert.AlertType.CONFIRMATION,"Success!!!").show();
            }
            else {
                new Alert(Alert.AlertType.ERROR,"failed to login!!!").show();
            }

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR,"Something went wrong!!!").show();
        }
    }

}
