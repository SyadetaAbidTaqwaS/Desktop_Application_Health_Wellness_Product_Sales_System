package com.gstock.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gstock.models.KategoriProduk;
import com.gstock.models.Model;
import com.gstock.models.Produk;
import com.gstock.utils.IdGenerator;

public class ProductRepository {
    public static List<Produk> findAll() throws SQLException {
        List<Produk> products = new ArrayList<>();
        String SQL = "SELECT \n" + //
                "P.id_produk, \n" +
                "KP.id_kategori_produk, \n" +
                "S.id_stok, \n" +
                "P.nama_produk,\n" + //
                "KP.nama_kategori,\n" + //
                "S.jumlah_stok,\n" + //
                "P.harga,\n" + //
                "S.last_update \n" + //
                "FROM \n" + //
                "produk P\n" + //
                "JOIN \n" + //
                "kategori_produk KP ON P.id_kategori_produk = KP.id_kategori_produk\n" + //
                "JOIN \n" + //
                "stok S ON P.id_produk = S.id_produk \n" + //
                "WHERE P.is_available = TRUE";
        ResultSet ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL).executeQuery();
        while (ps.next()) {
            Produk produk = new Produk(
                    ps.getString("P.id_produk"),
                    ps.getString("KP.id_kategori_produk"),
                    ps.getString("S.id_stok"),
                    ps.getString("P.nama_produk"),
                    ps.getString("KP.nama_kategori"),
                    ps.getInt("S.jumlah_stok"),
                    ps.getDouble("P.harga"),
                    ps.getTimestamp("S.last_update"));
            products.add(produk);
        }
        return products;
    }

    public static List<KategoriProduk> getCategoryProduct() {
        List<KategoriProduk> categoryProducts = new ArrayList<>();
        String SQL = "SELECT id_kategori_produk, nama_kategori FROM kategori_produk";
        try {
            ResultSet ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL).executeQuery();
            while (ps.next()) {
                KategoriProduk kp = new KategoriProduk(
                        ps.getString("id_kategori_produk"),
                        ps.getString("nama_kategori"));
                categoryProducts.add(kp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categoryProducts;
    }

    public static void editProduct(String produkName, String price, String stok, String namaKategori,
            String idCategory, String idProduk, Boolean isNewCategory) throws SQLException {

        Connection connection = Model.getInstance().getAuthFactory().getSession();
        connection.setAutoCommit(false);

        if (isNewCategory) {
            System.out.println("masuk sini");
            insertNewCategory(idCategory, namaKategori, connection);
        }

        try {
            updateProductData(idProduk, produkName, price, idCategory, connection);
            updateStokData(idProduk, stok, connection);

            connection.commit();
        } catch (SQLException | NumberFormatException e) {
            connection.rollback();
            throw e;
        } finally {
            if (connection != null) {
                connection.setAutoCommit(true);
            }
        }
    }

    private static void updateProductData(String idProduk, String produkName, String price, String idCategory,
            Connection connection)
            throws SQLException {
        String sql = "UPDATE produk SET nama_produk = ?, harga = ?, id_kategori_produk = ? WHERE id_produk = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, produkName);
            ps.setString(2, price);
            ps.setString(3, idCategory);
            ps.setString(4, idProduk);
            ps.executeUpdate();
        }
    }

    private static void updateStokData(String idProduk, String stok, Connection connection)
            throws SQLException {

        int jumlahStok = Integer.parseInt(stok);

        String sql = "UPDATE stok SET jumlah_stok = ?, last_update = NOW() WHERE id_produk = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, jumlahStok);
            ps.setString(2, idProduk);
            ps.executeUpdate();
        }
    }

    public static void addProduct(String productName, Double price, int stock, String categoryName,
            String oldCategoryId, String nextCategoryId)
            throws SQLException {

        Connection connection = Model.getInstance().getAuthFactory().getSession();
        connection.setAutoCommit(false);

        try {
            String productId = IdGenerator.generateNextId("produk", "id_produk", "PRD");
            String stockId = IdGenerator.generateNextId("stok", "id_stok", "STK");
            String categoryIdToUse = (nextCategoryId == null) ? oldCategoryId : nextCategoryId;

            if (nextCategoryId != null) {
                insertNewCategory(nextCategoryId, categoryName, connection);
            }

            insertProduct(productId, categoryIdToUse, productName, price, connection);
            insertStock(stockId, productId, stock, connection);
            connection.commit();

        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            if (connection != null) {
                connection.setAutoCommit(true);
            }
        }
    }

    private static void insertNewCategory(String categoryId, String categoryName, Connection connection)
            throws SQLException {

        String insertCategorySQL = "INSERT INTO kategori_produk (id_kategori_produk, nama_kategori) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(insertCategorySQL)) {
            ps.setString(1, categoryId);
            ps.setString(2, categoryName);
            ps.executeUpdate();
        }
    }

    private static void insertProduct(String productId, String categoryId, String productName, Double price,
            Connection connection)
            throws SQLException {

        String insertProductSQL = "INSERT INTO produk (id_produk, id_kategori_produk, nama_produk, harga, is_available) VALUES (?, ?, ?, ?, TRUE)";
        try (PreparedStatement ps = connection.prepareStatement(insertProductSQL)) {
            ps.setString(1, productId);
            ps.setString(2, categoryId);
            ps.setString(3, productName);
            ps.setDouble(4, price);
            ps.executeUpdate();
        }
    }

    private static void insertStock(String stockId, String productId, int stockAmount, Connection connection)
            throws SQLException {

        String insertStokSQL = "INSERT INTO stok (id_stok, id_produk, jumlah_stok, last_update) VALUES (?, ?, ?, NOW())";
        try (PreparedStatement ps = connection.prepareStatement(insertStokSQL)) {
            ps.setString(1, stockId);
            ps.setString(2, productId);
            ps.setInt(3, stockAmount);
            ps.executeUpdate();
        }
    }

    public static void removeProducts(String productName) throws SQLException {
        String SQL = "UPDATE produk\n" + //
                "SET is_available = FALSE\n" + //
                "WHERE nama_produk = ?";
        PreparedStatement ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL);
        ps.setString(1, productName);
        ps.executeUpdate();
    }

    public static void editStock(String productId, int newStock) throws SQLException {
        String SQL = "UPDATE stok\n" + //
                "SET jumlah_stok = ?,\n" + //
                "    last_update = NOW()\n" + //
                "WHERE id_produk = ?";
        PreparedStatement ps = Model.getInstance().getAuthFactory().getSession().prepareStatement(SQL);
        ps.setInt(1, newStock);
        ps.setString(2, productId);
        ps.executeUpdate();
    }

    public static String totalStok() throws SQLException {
        String SQL = "SELECT SUM(jumlah_stok) AS total_stok FROM stok";
        int totalStok = 0;

        Connection connection = Model.getInstance().getAuthFactory().getSession();

        try (PreparedStatement ps = connection.prepareStatement(SQL);
                ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                totalStok = rs.getInt("total_stok");
            }
        }

        return String.valueOf(totalStok);
    }
}
