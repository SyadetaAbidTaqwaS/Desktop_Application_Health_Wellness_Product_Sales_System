package com.gstock.controllers.owner;

import java.net.URL;
import java.util.ResourceBundle;

import com.gstock.models.DetailTransaksi;
import com.gstock.models.Model;
import com.gstock.repository.TransactionRepository;
import com.gstock.utils.Currency;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OwnerDetailTransactionController implements Initializable {

    @FXML
    private Text t_transactionId;
    @FXML
    private TableView<DetailTransaksi> tb_detail_transaction;
    @FXML
    private TableColumn<DetailTransaksi, String> col_produk;
    @FXML
    private TableColumn<DetailTransaksi, String> col_jumlah;
    @FXML
    private TableColumn<DetailTransaksi, Double> col_subtotal;
    @FXML
    private TableColumn<DetailTransaksi, Double> col_price;

    private ObservableList<DetailTransaksi> detailTransactionData;

    @FXML
    private AnchorPane popup;

    @FXML
    private Button close_btn;

    private double xOffset = 0;
    private double yOffset = 0;
    private Stage primaryStage;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        col_produk.setCellValueFactory(new PropertyValueFactory<>("namaProduk"));
        col_jumlah.setCellValueFactory(new PropertyValueFactory<>("jumlah"));
        col_subtotal.setCellValueFactory(new PropertyValueFactory<>("subtotal"));
        col_price.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

        tb_detail_transaction.setItems(detailTransactionData);

        col_subtotal.setCellFactory(tc -> new TableCell<DetailTransaksi, Double>() {
            @Override
            protected void updateItem(Double price, boolean empty) {
                super.updateItem(price, empty);
                if (empty || price == null) {
                    setText(null);
                } else {
                    setText(Currency.formatRupiah(price));
                }
            }
        });

        col_price.setCellFactory(tc -> new TableCell<DetailTransaksi, Double>() {
            @Override
            protected void updateItem(Double price, boolean empty) {
                super.updateItem(price, empty);
                if (empty || price == null) {
                    setText(null);
                } else {
                    setText(Currency.formatRupiah(price));
                }
            }
        });

        popup.setOnMousePressed(event -> {
            xOffset = event.getSceneX();
            yOffset = event.getSceneY();
        });

        popup.setOnMouseDragged(event -> {
            primaryStage.setX(event.getScreenX() - xOffset);
            primaryStage.setY(event.getScreenY() - yOffset);
        });

        close_btn.setOnAction(e -> {
            Model.getInstance().getViewsFactory().closeStage(primaryStage);
        });
    }

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }

    public void loadTransactionDetails(String transactionId) {
        t_transactionId.setText(transactionId);
        try {
            detailTransactionData = FXCollections
                    .observableArrayList(TransactionRepository.findAllDetail(transactionId));
        } catch (Exception e) {
            e.printStackTrace();
        }
        tb_detail_transaction.setItems(detailTransactionData);
    }
}
