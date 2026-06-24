package com.gstock.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gstock.models.DetailTransaksi;
import com.gstock.models.Model;
import com.gstock.models.Transaksi;
import com.gstock.utils.IdGenerator;

import javafx.scene.chart.XYChart;

public class TransactionRepository {

    public static List<Transaksi> findAll() throws SQLException {
        List<Transaksi> transactions = new ArrayList<>();
        String SQL = "SELECT T.id_transaksi,T.total_harga,T.tanggal,U.username,U.role FROM TRANSAKSI T JOIN USER U ON T.id_user = U.user_id";
        ResultSet ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL).executeQuery();
        while (ps.next()) {
            Transaksi transaksi = new Transaksi(
                    ps.getString("T.id_transaksi"),
                    ps.getString("U.username"),
                    ps.getDouble("T.total_harga"),
                    ps.getTimestamp("T.tanggal"));
            transactions.add(transaksi);
        }
        return transactions;
    }

    public static List<DetailTransaksi> findAllDetail(String target) throws SQLException {
        List<DetailTransaksi> transactions = new ArrayList<>();
        String SQL = "SELECT\r\n" +
                "P.nama_produk,\r\n" +
                "DT.quantity,\r\n" +
                "DT.harga_satuan,\r\n" +
                "DT.subtotal\r\n" +
                "FROM\r\n" +
                "detail_transaksi DT\r\n" +
                "LEFT JOIN\r\n" +
                "produk P ON DT.id_produk = P.id_produk\r\n" +
                "WHERE\r\n" +
                "DT.id_transaksi = '" + target + "'";
        ResultSet ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL).executeQuery();
        while (ps.next()) {
            DetailTransaksi transaksi = new DetailTransaksi(
                    ps.getString("P.nama_produk"),
                    ps.getInt("DT.quantity"),
                    ps.getDouble("DT.harga_satuan"),
                    ps.getDouble("DT.subtotal"));
            transactions.add(transaksi);
        }
        return transactions;
    }

    public static XYChart.Series<String, Number> getTransactionCountByDate() throws SQLException {

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Jumlah Transaksi Harian");

        String SQL = "SELECT DATE(tanggal) AS Tanggal, COUNT(id_transaksi) AS JumlahTransaksi "
                + "FROM transaksi GROUP BY Tanggal ORDER BY Tanggal";

        try (PreparedStatement ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String tanggal = rs.getString("Tanggal");
                int jumlah = rs.getInt("JumlahTransaksi");

                series.getData().add(new XYChart.Data<>(tanggal, jumlah));
            }
        }
        return series;
    }

    public static String saveTransaction(String userId, double total) throws SQLException {
        String transactionId = IdGenerator.generateNextId("transaksi", "id_transaksi", "TR");

        String insertTransactionSQL = "INSERT INTO transaksi (id_transaksi, id_user, total_harga, tanggal) VALUES (?, ?, ?, NOW())";
        PreparedStatement ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(insertTransactionSQL);
        ps.setString(1, transactionId);
        ps.setString(2, userId);
        ps.setDouble(3, total);
        ps.executeUpdate();

        return transactionId;
    }

    public static void detailTransaction(String transactionId, String productId, int quantity, double unitPrice,
            double subtotal) throws SQLException {
        String idDetailTransaksi = IdGenerator.generateNextId("detail_transaksi", "id_detail_transaksi", "DTR");
        String insertDetailSQL = "INSERT INTO detail_transaksi (id_detail_transaksi, id_transaksi, id_produk, quantity, harga_satuan, subtotal) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = Model.getInstance().getAuthFactory().getSession()
                .prepareStatement(insertDetailSQL);
        ps.setString(1, idDetailTransaksi);
        ps.setString(2, transactionId);
        ps.setString(3, productId);
        ps.setInt(4, quantity);
        ps.setDouble(5, unitPrice);
        ps.setDouble(6, subtotal);
        ps.executeUpdate();
    }

    public static Double totalRevenue() throws SQLException {
        String SQL = "SELECT SUM(total_harga) AS total_revenue FROM transaksi";
        Double totalRevenue = 0.0;

        Connection connection = Model.getInstance().getAuthFactory().getSession();

        try (PreparedStatement ps = connection.prepareStatement(SQL);
                ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                totalRevenue = rs.getDouble("total_revenue");
            }
        }

        return totalRevenue;
    }

    public static String totalItemsSold() throws SQLException {
        String SQL = "SELECT SUM(quantity) AS total_item FROM detail_transaksi";
        int totalRevenue = 0;

        Connection connection = Model.getInstance().getAuthFactory().getSession();
        try (PreparedStatement ps = connection.prepareStatement(SQL);
                ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                totalRevenue = rs.getInt("total_item");
            }
        }
        return String.valueOf(totalRevenue) + " Pcs";
    }
}
