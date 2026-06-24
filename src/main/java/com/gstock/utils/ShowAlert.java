package com.gstock.utils;

import com.gstock.controllers.AlertController;
import com.gstock.models.Model;

import javafx.stage.Stage;

public class ShowAlert {
    public static void alert(String content, Stage primaryStage, AlertController.AlertType type) {
        AlertController alert = Model.getInstance().getViewsFactory().showAlert(primaryStage);
        alert.setAlertType(type);
        alert.setMessage(content);
        alert.getPrimaryButton().setOnAction(ev -> {
            Stage stg = (Stage) alert.getPrimaryButton().getScene().getWindow();
            stg.close();
        });
    }
}
