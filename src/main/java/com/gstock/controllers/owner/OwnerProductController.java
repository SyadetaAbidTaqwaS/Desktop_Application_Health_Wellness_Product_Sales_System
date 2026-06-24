package com.gstock.controllers.owner;

import java.net.URL;
import java.security.Timestamp;
import java.sql.SQLException;
import java.util.ResourceBundle;

import com.gstock.controllers.AlertController;
import com.gstock.models.Model;
import com.gstock.models.Produk;
import com.gstock.repository.ProductRepository;
import com.gstock.utils.Currency;
import com.gstock.utils.RefreshListener;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Callback;

public class OwnerProductController implements Initializable, RefreshListener {

    @FXML
    private Button add_produk_btn;
    @FXML
    private TextField search_field;
    @FXML
    private TableView<Produk> tb_product;
    @FXML
    private TableColumn<Produk, String> col_productName;
    @FXML
    private TableColumn<Produk, String> col_category;
    @FXML
    private TableColumn<Produk, Double> col_price;
    @FXML
    private TableColumn<Produk, Integer> col_stock;
    @FXML
    private TableColumn<Produk, Timestamp> col_lastUpdate;
    @FXML
    private TableColumn<Produk, Void> col_action;

    private ObservableList<Produk> productData;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        col_productName.setCellValueFactory(new PropertyValueFactory<>("namaProduk"));
        col_category.setCellValueFactory(new PropertyValueFactory<>("kategoriProduk"));
        col_price.setCellValueFactory(new PropertyValueFactory<>("harga"));
        col_stock.setCellValueFactory(new PropertyValueFactory<>("stok"));
        col_lastUpdate.setCellValueFactory(new PropertyValueFactory<>("lastUpdate"));

        col_price.setCellFactory(tc -> new TableCell<Produk, Double>() {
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

        setupActionColumn();
        loadData();

        add_produk_btn.onActionProperty().set(event -> {
            Stage stage = (Stage) add_produk_btn.getScene().getWindow();
            Model.getInstance().getViewsFactory().showAddProductView(stage, this);
        });

        search_field.onKeyPressedProperty().set(event -> {
            String keyword = search_field.getText().toLowerCase();
            ObservableList<Produk> filteredList = FXCollections.observableArrayList();
            for (Produk produk : productData) {
                if (produk.getNamaProduk().toLowerCase().contains(keyword) ||
                        produk.getKategoriProduk().toLowerCase().contains(keyword)) {
                    filteredList.add(produk);
                }
            }
            tb_product.setItems(filteredList);
        });
    }

    private void loadData() {
        try {
            productData = FXCollections.observableArrayList(ProductRepository.findAll());
            if (tb_product != null) {
                tb_product.setItems(productData);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void refreshData() {
        loadData();
    }

    private void setupActionColumn() {
        col_action.setCellFactory(new Callback<TableColumn<Produk, Void>, TableCell<Produk, Void>>() {
            @Override
            public TableCell<Produk, Void> call(TableColumn<Produk, Void> param) {
                return new TableCell<Produk, Void>() {
                    private final HBox container = new HBox();
                    private final FontAwesomeIconView editIcon = new FontAwesomeIconView();
                    private final FontAwesomeIconView deleteIcon = new FontAwesomeIconView();

                    {
                        container.setSpacing(10);
                        container.setAlignment(Pos.CENTER);
                        container.getStyleClass().add("action-icons-container");

                        editIcon.setGlyphName("EDIT");
                        editIcon.setSize("16");
                        editIcon.getStyleClass().add("edit-icon");
                        Tooltip editTooltip = new Tooltip("Edit Produk");
                        editTooltip.getStyleClass().add("tooltip");
                        Tooltip.install(editIcon, editTooltip);

                        deleteIcon.setGlyphName("TRASH");
                        deleteIcon.setSize("16");
                        deleteIcon.getStyleClass().add("delete-icon");
                        Tooltip deleteTooltip = new Tooltip("Hapus Produk");
                        deleteTooltip.getStyleClass().add("tooltip");
                        Tooltip.install(deleteIcon, deleteTooltip);

                        container.getChildren().addAll(editIcon, deleteIcon);

                        editIcon.setOnMouseClicked(event -> {
                            if (!isEmpty()) {
                                Stage stg = (Stage) add_produk_btn.getScene().getWindow();
                                try {
                                    Model.getInstance().getViewsFactory().showEditProductView(stg,
                                            getTableView().getItems().get(getIndex()), OwnerProductController.this);
                                } catch (SQLException e) {
                                    e.printStackTrace();
                                }
                                // Produk product = getTableView().getItems().get(getIndex());
                            }
                        });

                        deleteIcon.setOnMouseClicked(event -> {
                            if (!isEmpty()) {
                                Produk product = getTableView().getItems().get(getIndex());
                                Stage primaryStage = (Stage) deleteIcon.getScene().getWindow();
                                AlertController popupConfirm = Model.getInstance().getViewsFactory()
                                        .showAlert(primaryStage);

                                popupConfirm.setAlertType(AlertController.AlertType.CONFIRMATION);
                                popupConfirm.setMessage("Apakah Anda yakin ingin menghapus produk ini?");
                                popupConfirm.getPrimaryButton().setOnAction(ev -> {
                                    try {
                                        getTableView().getItems().remove(product);
                                        ProductRepository.removeProducts(product.getNamaProduk());
                                        refreshData();
                                    } catch (SQLException e) {
                                        e.printStackTrace();
                                    }
                                    Stage stg = (Stage) popupConfirm.getPrimaryButton().getScene().getWindow();
                                    stg.close();
                                });

                                popupConfirm.getSecondaryButton().setOnAction(ev -> {
                                    Stage stg = (Stage) popupConfirm.getSecondaryButton().getScene().getWindow();
                                    stg.close();
                                });
                            }
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(container);
                        }
                    }
                };
            }
        });
    }

}
