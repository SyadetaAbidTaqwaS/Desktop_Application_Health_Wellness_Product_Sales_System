package com.gstock.controllers.owner;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import com.gstock.models.Model;
import com.gstock.models.Transaksi;
import com.gstock.repository.ProductRepository;
import com.gstock.repository.TransactionRepository;
import com.gstock.utils.Currency;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.util.Callback;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OwnerTransactionController implements Initializable {

    @FXML
    private Label total_revenue;
    @FXML
    private Label total_stok;
    @FXML
    private Label total_item_sold;
    @FXML
    private Text welcome_message;
    @FXML
    private TableView<Transaksi> tb_transaction;
    @FXML
    private TableColumn<Transaksi, String> col_date;
    @FXML
    private TableColumn<Transaksi, String> col_username;
    @FXML
    private TableColumn<Transaksi, String> col_transactionId;
    @FXML
    private TableColumn<Transaksi, Double> col_price;
    @FXML
    private TableColumn<Transaksi, Void> col_detail_btn;

    private ObservableList<Transaksi> transactionData;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            String revenue = Currency.formatRupiah(TransactionRepository.totalRevenue());
            total_revenue.setText(revenue);

            total_stok.setText(ProductRepository.totalStok());
            total_item_sold.setText(TransactionRepository.totalItemsSold());

            transactionData = FXCollections.observableArrayList(TransactionRepository.findAll());

            welcome_message
                    .setText("Welcome Back, " + Model.getInstance().getAuthFactory().getCurrentUser().getUsername());
        } catch (SQLException e) {
            e.printStackTrace();
        }

        col_date.setCellValueFactory(new PropertyValueFactory<>("TanggalTransaksi"));
        col_username.setCellValueFactory(new PropertyValueFactory<>("Username"));
        col_transactionId.setCellValueFactory(new PropertyValueFactory<>("transaksiId"));
        col_price.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));

        Callback<TableColumn<Transaksi, Void>, TableCell<Transaksi, Void>> cellFactory = new Callback<>() {
            @Override
            public TableCell<Transaksi, Void> call(final TableColumn<Transaksi, Void> param) {
                final TableCell<Transaksi, Void> cell = new TableCell<>() {
                    private final Button btn = new Button("Detail");
                    {
                        btn.getStyleClass().add("detail-btn");
                        btn.setOnAction((ActionEvent event) -> {
                            Transaksi data = getTableView().getItems().get(getIndex());
                            Stage stage = (Stage) btn.getScene().getWindow();
                            Model.getInstance().getViewsFactory().showDetailTransactionView(stage,
                                    data.getTransaksiId());
                        });
                    }

                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btn);
                        }
                    }
                };
                return cell;
            }
        };

        col_price.setCellFactory(tc -> new TableCell<Transaksi, Double>() {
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

        col_detail_btn.setCellFactory(cellFactory);
        tb_transaction.setItems(transactionData);
    }
}
