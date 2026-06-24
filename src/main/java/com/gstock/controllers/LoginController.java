package com.gstock.controllers;

import java.sql.SQLException;

import com.gstock.models.Model;
import com.gstock.models.User;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Controller untuk menangani proses login dan transisi ke Dashboard.
 * 
 * @author masami
 */

public class LoginController {
    @FXML
    public TextField f_user;

    @FXML
    public TextField f_password;

    @FXML
    public Button login_btn;

    @FXML
    public void initialize() {
        login_btn.setOnAction(e -> {
            String username = f_user.getText();
            String password = f_password.getText();

            User user = Model.getInstance().getAuthFactory().login(username, password);
            try {
                Model.getInstance().getAuthFactory().saveSession(user);
            } catch (SQLException e1) {
            }
            if (user != null) {
                Model.getInstance().getViewsFactory().closeStage((Stage) login_btn.getScene().getWindow());
                if (user.getRole().equals("Owner")) {
                    Model.getInstance().getViewsFactory().showOwnerWindow();
                } else {
                    Model.getInstance().getViewsFactory().showKasirWindow();
                }

            } else {
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Login Gagal");
                alert.setHeaderText("Username atau Password salah");
                alert.setContentText("Silakan coba lagi.");
                alert.showAndWait();
            }
        });
    }
}