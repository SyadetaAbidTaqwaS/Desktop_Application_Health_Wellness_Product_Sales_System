package com.gstock.controllers.owner;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import com.gstock.controllers.AlertController;
import com.gstock.models.KategoriProduk;
import com.gstock.models.Model;
import com.gstock.models.Produk;
import com.gstock.repository.ProductRepository;
import com.gstock.utils.IdGenerator;
import com.gstock.utils.RefreshListener;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OwnerEditProductController implements Initializable {
    @FXML
    private AnchorPane popup;

    @FXML
    private Text title;

    @FXML
    private TextField f_product_name;

    @FXML
    private ComboBox<String> cb_category;

    @FXML
    private TextField f_price;

    @FXML
    private TextField f_stock;

    @FXML
    private Button cancel_btn;
    @FXML
    private Button save_btn;

    private Stage primaryStage;

    private Produk currentProduct;
    private ObservableList<KategoriProduk> kategori_produk;
    private double xOffset = 0;
    private double yOffset = 0;
    private RefreshListener refreshListener;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        title.setText("Edit Produk");

        kategori_produk = FXCollections.observableArrayList(
                ProductRepository.getCategoryProduct());
        ObservableList<String> nama_kategori = FXCollections.observableArrayList();
        for (KategoriProduk kp : kategori_produk)
            nama_kategori.add(kp.getNamaKategori());

        cb_category.setItems(nama_kategori);

        popup.setOnMousePressed(event -> {
            xOffset = event.getSceneX();
            yOffset = event.getSceneY();
        });

        popup.setOnMouseDragged(event -> {
            primaryStage.setX(event.getScreenX() - xOffset);
            primaryStage.setY(event.getScreenY() - yOffset);
        });

        save_btn.setOnAction(e -> {
            if (f_product_name.getText().isEmpty() || cb_category.getValue().isEmpty() ||
                    f_price.getText().isEmpty() || f_stock.getText().isEmpty()) {
                AlertController popup = Model.getInstance().getViewsFactory().showAlert(primaryStage);
                popup.setAlertType(AlertController.AlertType.ERROR);
                popup.setMessage("Semua field harus diisi");
                popup.getPrimaryButton().setOnAction(ev -> {
                    Stage stg = (Stage) popup.getPrimaryButton().getScene().getWindow();
                    stg.close();
                });

                return;
            } else if (!f_price.getText().matches("\\d+(\\.\\d+)?") || !f_stock.getText().matches("\\d+")) {
                AlertController popup = Model.getInstance().getViewsFactory().showAlert(primaryStage);
                popup.setAlertType(AlertController.AlertType.ERROR);
                popup.setMessage("Harga harus berupa angka dan Stok harus berupa bilangan bulat");
                popup.getPrimaryButton().setOnAction(ev -> {
                    Stage stg = (Stage) popup.getPrimaryButton().getScene().getWindow();
                    stg.close();
                });
                return;
            }

            try {
                if (kategori_produk.stream()
                        .noneMatch(kp -> kp.getNamaKategori().toLowerCase()
                                .equals(cb_category.getValue().toLowerCase()))) {
                    String newCategoryId = IdGenerator.generateNextId("kategori_produk", "id_kategori_produk",
                            "KP");

                    System.out.println("new category id: " + newCategoryId);

                    ProductRepository.editProduct(f_product_name.getText(), f_price.getText(),
                            f_stock.getText(),
                            cb_category.getValue(), newCategoryId,
                            currentProduct.getProdukId(), true);
                } else if (!currentProduct.getKategoriProduk().equals(cb_category.getValue())) {
                    for (KategoriProduk kp : kategori_produk) {
                        if (kp.getNamaKategori().equals(cb_category.getValue())) {
                            ProductRepository.editProduct(f_product_name.getText(), f_price.getText(),
                                    f_stock.getText(),
                                    cb_category.getValue(), kp.getKategoriId(),
                                    currentProduct.getProdukId(),
                                    false);
                        }
                    }
                }

                else {
                    ProductRepository.editProduct(f_product_name.getText(), f_price.getText(), f_stock.getText(),
                            cb_category.getValue(), currentProduct.getKategoriId(), currentProduct.getProdukId(),
                            false);
                }

            } catch (SQLException e1) {
                e1.printStackTrace();
            }

            if (refreshListener != null) {
                refreshListener.refreshData();
            }

            AlertController popup = Model.getInstance().getViewsFactory().showAlert(primaryStage);
            popup.setAlertType(AlertController.AlertType.SUCCESS);
            popup.setMessage("Data berhasil diedit");
            popup.getPrimaryButton().setOnAction(ev -> {
                Stage stg = (Stage) popup.getPrimaryButton().getScene().getWindow();
                stg.close();
                Model.getInstance().getViewsFactory().closeStage(primaryStage);
            });
        });

        cancel_btn.setOnAction(e -> {
            Model.getInstance().getViewsFactory().closeStage(primaryStage);
        });
    }

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }

    public void setRefreshListener(RefreshListener listener) {
        this.refreshListener = listener;
    }

    public void setField(Produk product) throws SQLException {
        f_product_name.setText(product.getNamaProduk());
        cb_category.setValue(product.getKategoriProduk());
        f_price.setText(String.valueOf(product.getHarga()));
        f_stock.setText(String.valueOf(product.getStok()));
        currentProduct = product;
    }
}
