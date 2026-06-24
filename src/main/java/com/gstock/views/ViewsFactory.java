package com.gstock.views;

import java.sql.SQLException;

import com.gstock.controllers.AlertController;
import com.gstock.controllers.kasir.KasirTransaksiController;
import com.gstock.controllers.owner.OwnerAddProductController;
import com.gstock.controllers.owner.OwnerController;
import com.gstock.controllers.owner.OwnerDetailTransactionController;
import com.gstock.controllers.owner.OwnerEditProductController;
import com.gstock.models.Produk;
import com.gstock.utils.RefreshListener;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class ViewsFactory {
    // Login view
    private final String LOGIN_VIEW = "/com/gstock/views/login.fxml";

    // Owner views
    private final String OWNER_DASHBOARD = "/com/gstock/views/owner/ownerDashboard.fxml";
    private final String OWNER_VIEW = "/com/gstock/views/owner/owner.fxml";
    private final String OWNER_TRANSACTION = "/com/gstock/views/Owner/ownerTransactions.fxml";
    private final String OWNER_PROFILE = "/com/gstock/views/owner/ownerProfile.fxml";
    private final String OWNER_DETAIL_TRANSACTION = "/com/gstock/views/owner/ownerDetailTransaction.fxml";
    private final String OWNER_PRODUCTS = "/com/gstock/views/owner/ownerProduct.fxml";
    private final String OWNER_ADD_PRODUCT = "/com/gstock/views/owner/ownerAddProduct.fxml";

    // Cached views
    private AnchorPane dashboardView;
    private AnchorPane transactionView;
    private AnchorPane profileView;

    private final StringProperty ownerSelectedMenuItem;

    public ViewsFactory() {
        this.ownerSelectedMenuItem = new SimpleStringProperty("");
    }

    public StringProperty ownerSelectedMenuItemItem() {
        return ownerSelectedMenuItem;
    }

    public AnchorPane getDashboardView() {
        if (dashboardView == null) {
            try {
                dashboardView = new FXMLLoader(getClass().getResource(OWNER_DASHBOARD)).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return dashboardView;
    }

    public AnchorPane getProductsView() {
        try {
            return new FXMLLoader(getClass().getResource(OWNER_PRODUCTS)).load();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public AnchorPane getTransactionView() {
        if (transactionView == null) {
            try {
                transactionView = new FXMLLoader(getClass().getResource(OWNER_TRANSACTION)).load();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return transactionView;
    }

    public AnchorPane getProfileView() {

        try {
            profileView = new FXMLLoader(getClass().getResource(OWNER_PROFILE)).load();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return profileView;
    }

    public AlertController showAlert(Stage primaryStage) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/gstock/views/alert.fxml"));
        AlertController alertController = new AlertController();
        fxmlLoader.setController(alertController);

        createPopUp(primaryStage, fxmlLoader);
        return alertController;
    }

    public void showLoginView() {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(LOGIN_VIEW));
        createStage(fxmlLoader, false);
    }

    public void showKasirWindow() {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/gstock/views/kasir/kasirTransaksi.fxml"));
        KasirTransaksiController kasirController = new KasirTransaksiController();
        fxmlLoader.setController(kasirController);

        createStage(fxmlLoader, true);
        kasirController.setPrimaryStage();
    }

    public void showOwnerWindow() {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(OWNER_VIEW));
        OwnerController ownerController = new OwnerController();
        fxmlLoader.setController(ownerController);
        createStage(fxmlLoader, true);
    }

    public void showDetailTransactionView(Stage primaryStage, String transactionId) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(OWNER_DETAIL_TRANSACTION));
        OwnerDetailTransactionController ownerDetailTransaction = new OwnerDetailTransactionController();
        fxmlLoader.setController(ownerDetailTransaction);

        Stage popStage = createPopUp(primaryStage, fxmlLoader);
        ownerDetailTransaction.loadTransactionDetails(transactionId);
        ownerDetailTransaction.setPrimaryStage(popStage);
    }

    public void showAddProductView(Stage primaryStage, RefreshListener refreshListener) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(OWNER_ADD_PRODUCT));
        OwnerAddProductController ownerAddProductController = new OwnerAddProductController();
        fxmlLoader.setController(ownerAddProductController);
        ownerAddProductController.setRefreshListener(refreshListener);

        Stage popStage = createPopUp(primaryStage, fxmlLoader);
        ownerAddProductController.setPrimaryStage(popStage);
    }

    public void showEditProductView(Stage primaryStage, Produk product, RefreshListener refreshListener)
            throws SQLException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(OWNER_ADD_PRODUCT));
        OwnerEditProductController editProductController = new OwnerEditProductController();
        fxmlLoader.setController(editProductController);
        editProductController.setRefreshListener(refreshListener);

        Stage popStage = createPopUp(primaryStage, fxmlLoader);
        editProductController.setField(product);
        editProductController.setPrimaryStage(popStage);
    }

    private void createStage(FXMLLoader loader, Boolean isFullScreen) {
        Scene scene = null;
        try {
            scene = new Scene(loader.load());
        } catch (Exception e) {
            e.printStackTrace();
        }
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("GStock Application");
        stage.setFullScreen(isFullScreen);
        stage.setResizable(false);
        stage.show();
    }

    private Stage createPopUp(Stage primaryStage, FXMLLoader loader) {
        Scene scene = null;
        try {
            scene = new Scene(loader.load());
        } catch (Exception e) {
            e.printStackTrace();
        }
        scene.setFill(Color.TRANSPARENT);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setAlwaysOnTop(true);
        stage.initOwner(primaryStage);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();
        return stage;
    }

    public void closeStage(Stage stage) {
        stage.close();
    }
}
