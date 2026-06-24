package com.gstock.controllers.owner;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

import com.gstock.models.Model;

/**
 *
 * @author masami
 */
public class OwnerMenuController implements Initializable {
    @FXML
    public Button dashboard_btn;
    @FXML
    public Button profile_btn;
    @FXML
    public Button product_btn;
    @FXML
    public Button transaction_btn;
    @FXML
    public Button logout_btn;
    @FXML
    public VBox sidebar_box;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        dashboard_btn.setOnAction(e -> {
            Model.getInstance().getViewsFactory().ownerSelectedMenuItemItem().set("DASHBOARD");
        });

        profile_btn.setOnAction(e -> {
            Model.getInstance().getViewsFactory().ownerSelectedMenuItemItem().set("PROFILE");
        });

        product_btn.setOnAction(e -> {
            Model.getInstance().getViewsFactory().ownerSelectedMenuItemItem().set("PRODUCT");
        });

        transaction_btn.setOnAction(e -> {
            Model.getInstance().getViewsFactory().ownerSelectedMenuItemItem().set("TRANSACTION");
        });

        logout_btn.setOnAction(e -> {
            Model.getInstance().getAuthFactory().logout();
            Model.getInstance().getViewsFactory().closeStage((Stage) logout_btn.getScene().getWindow());
            Model.getInstance().getViewsFactory().showLoginView();
        });
    }

}