package com.gstock.controllers.owner;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import com.gstock.models.Model;
import com.gstock.repository.ProductRepository;
import com.gstock.repository.TransactionRepository;
import com.gstock.utils.Currency;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.text.Text;

public class OwnerDashboardController implements Initializable {

    @FXML
    private Text welcome_message;
    @FXML
    private Label total_revenue;
    @FXML
    private Label total_stok;
    @FXML
    private Label total_item_sold;

    @FXML
    private LineChart<String, Number> transactionChart;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            welcome_message
                    .setText("Welcome Back, " + Model.getInstance().getAuthFactory().getCurrentUser().getUsername());
            String revenue = Currency.formatRupiah(TransactionRepository.totalRevenue());
            total_revenue.setText(revenue);

            total_stok.setText(ProductRepository.totalStok());
            total_item_sold.setText(TransactionRepository.totalItemsSold());
            loadTransactionData();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void loadTransactionData() {
        transactionChart.getData().clear();

        try {
            XYChart.Series<String, Number> transactionSeries = TransactionRepository.getTransactionCountByDate();

            transactionChart.getData().add(transactionSeries);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
