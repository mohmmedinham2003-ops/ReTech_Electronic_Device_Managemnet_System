package controller.login;

import controller.scene.SceneManager;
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

        if (loginDto.getUserName().isEmpty()
                || loginDto.getPassword().isEmpty()) {

            new Alert(Alert.AlertType.WARNING,
                    "Please fill all fields!").show();

            return;
        }

        try {

            boolean isLogin = loginService.loginUser(loginDto);

            if (isLogin) {

                new Alert(Alert.AlertType.CONFIRMATION,
                        "Login Successful!").show();
                SceneManager.switchPage("/view/main_dashboard_page.fxml");

            } else {

                new Alert(Alert.AlertType.ERROR,
                        "Invalid username or password!").show();
            }

        } catch (Exception e) {

            e.printStackTrace();

            new Alert(Alert.AlertType.ERROR,
                    "Something went wrong!").show();
        }
    }

}
