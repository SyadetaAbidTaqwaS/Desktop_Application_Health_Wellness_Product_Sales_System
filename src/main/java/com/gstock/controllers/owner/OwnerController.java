package com.gstock.controllers.owner;

import java.net.URL;
import java.util.ResourceBundle;

import com.gstock.models.Model;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;

/**
 *
 * @author masami
 */

public class OwnerController implements Initializable {
    @FXML
    public BorderPane owner_main_borderpane;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Model.getInstance().getViewsFactory().ownerSelectedMenuItemItem().addListener((obs, oldVal, newVal) -> {
            switch (newVal) {
                case "DASHBOARD":
                    owner_main_borderpane.setCenter(Model.getInstance().getViewsFactory().getDashboardView());
                    break;
                case "TRANSACTION":
                    owner_main_borderpane.setCenter(Model.getInstance().getViewsFactory().getTransactionView());
                    break;
                case "PRODUCT":
                    owner_main_borderpane.setCenter(Model.getInstance().getViewsFactory().getProductsView());
                    break;
                case "PROFILE":
                    owner_main_borderpane.setCenter(Model.getInstance().getViewsFactory().getProfileView());
                    break;
                default:
                    break;
            }
        });
    }
}