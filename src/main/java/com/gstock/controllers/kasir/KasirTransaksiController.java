package com.gstock.controllers.kasir;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import com.gstock.controllers.AlertController;
import com.gstock.models.CartItem;
import com.gstock.models.Model;
import com.gstock.models.Produk;
import com.gstock.repository.ProductRepository;
import com.gstock.repository.TransactionRepository;
import com.gstock.utils.Currency;
import com.gstock.utils.ShowAlert;

public class KasirTransaksiController implements Initializable {

    @FXML
    private VBox productGrid;
    @FXML
    private TextField productSearchField;
    @FXML
    private Label itemCountLabel;
    @FXML
    private TableView<CartItem> cartTable;
    @FXML
    private TableColumn<CartItem, String> col_cartProduct;
    @FXML
    private TableColumn<CartItem, Integer> col_cartQty;
    @FXML
    private TableColumn<CartItem, String> col_cartPrice;
    @FXML
    private TableColumn<CartItem, String> col_cartSubtotal;
    @FXML
    private TableColumn<CartItem, Void> col_cartAction;
    @FXML
    private Label totalItemsLabel;
    @FXML
    private Label totalPriceLabel;
    @FXML
    private TextField cashField;
    @FXML
    private Label changeLabel;
    @FXML
    private Button clearCartButton;
    @FXML
    private Button processPaymentButton;
    @FXML
    private Button logout_btn;

    private ObservableList<CartItem> cartItems = FXCollections.observableArrayList();
    private ObservableList<Produk> products = FXCollections.observableArrayList();
    private Stage primaryStage;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            setupCartTable();
            setupSearch();
            loadProductCards();
            setupEventHandlers();
            logout();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private void setupCartTable() {
        col_cartProduct.setCellValueFactory(cellData -> cellData.getValue().productNameProperty());
        col_cartQty.setCellValueFactory(cellData -> cellData.getValue().quantityProperty().asObject());
        col_cartPrice.setCellValueFactory(cellData -> cellData.getValue().priceFormattedProperty());
        col_cartSubtotal.setCellValueFactory(cellData -> cellData.getValue().subtotalFormattedProperty());

        col_cartAction.setCellFactory(new Callback<TableColumn<CartItem, Void>, TableCell<CartItem, Void>>() {
            @Override
            public TableCell<CartItem, Void> call(TableColumn<CartItem, Void> param) {
                return new TableCell<CartItem, Void>() {
                    private final Button removeButton = new Button("Hapus");

                    {
                        removeButton.getStyleClass().add("remove-btn");
                        removeButton.setOnAction(event -> {
                            CartItem item = getTableView().getItems().get(getIndex());
                            removeFromCart(item);
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(removeButton);
                        }
                    }
                };
            }
        });

        cartTable.setItems(cartItems);
    }

    private void setupSearch() {
        productSearchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filterProducts(newValue);
        });
    }

    private void loadProductCards() throws SQLException {
        productGrid.getChildren().clear();

        loadProduct();
        for (Produk product : products) {
            createProdukCard(product);
        }
    }

    private void loadProduct() throws SQLException {
        ProductRepository.findAll().forEach(produk -> products.add(produk));
    }

    private void createProdukCard(Produk product) {
        VBox productCard = new VBox();
        productCard.getStyleClass().add("product-card");
        productCard.setPrefWidth(280);

        Text productName = new Text(product.getNamaProduk());
        productName.getStyleClass().add("product-name");
        productName.setWrappingWidth(240);

        Text productCategory = new Text(product.getKategoriProduk());
        productCategory.getStyleClass().add("product-category");

        Text productPrice = new Text(Currency.formatRupiah(product.getHarga()));
        productPrice.getStyleClass().add("product-price");

        Text productStock = new Text("Stok: " + product.getStok() + " pcs");
        productStock.getStyleClass().add("product-stock");

        if (product.getStok() <= 5) {
            productStock.getStyleClass().add("stock-low");
        } else if (product.getStok() == 0) {
            productStock.getStyleClass().add("stock-warning");
        } else {
            productStock.getStyleClass().add("stock-normal");
        }

        Button addToCartBtn = new Button("Tambah");
        addToCartBtn.getStyleClass().add("add-to-cart-btn");
        addToCartBtn.setOnAction(e -> addToCart(product));

        if (product.getStok() == 0) {
            addToCartBtn.setDisable(true);
            addToCartBtn.setText("Stok Habis");
        }

        HBox bottomRow = new HBox();
        bottomRow.setSpacing(15);
        bottomRow.setAlignment(Pos.CENTER_LEFT);
        bottomRow.getChildren().addAll(productStock, addToCartBtn);

        productCard.setSpacing(8);
        productCard.getChildren().addAll(
                productName,
                productCategory,
                productPrice,
                bottomRow);

        if (product.getStok() > 0) {
            productCard.setOnMouseClicked(e -> addToCart(product));
        }

        productGrid.getChildren().add(productCard);
    }

    public void addToCart(Produk product) {
        boolean found = false;
        for (CartItem item : cartItems) {
            if (item.getProductId().equals(product.getProdukId())) {
                if (item.getQuantity() + 1 <= product.getStok()) {
                    item.setQuantity(item.getQuantity() + 1);
                    found = true;
                    break;
                } else {
                    showAlert("Stok produk " + product.getNamaProduk() + " tidak mencukupi.",
                            AlertController.AlertType.WARNING);
                    return;
                }
            }
        }

        if (!found) {
            if (product.getStok() > 0) {
                CartItem newItem = new CartItem(
                        product.getProdukId(),
                        product.getNamaProduk(),
                        product.getHarga(),
                        1);
                cartItems.add(newItem);
            } else {
                showAlert("Produk " + product.getNamaProduk() + " stoknya habis.", AlertController.AlertType.WARNING);
                return;
            }
        }

        updateCartSummary();
        updateProductCardStock(product);
    }

    private void updateProductCardStock(Produk product) {
        for (int i = 0; i < productGrid.getChildren().size(); i++) {
            VBox card = (VBox) productGrid.getChildren().get(i);
            Text productName = (Text) card.getChildren().get(0);
            if (productName.getText().equals(product.getNamaProduk())) {
                HBox bottomRow = (HBox) card.getChildren().get(3);
                Text stockText = (Text) bottomRow.getChildren().get(0);

                int currentStock = product.getStok() - getCartQuantity(product.getProdukId());
                stockText.setText("Stok: " + currentStock + " pcs");

                stockText.getStyleClass().removeAll("stock-normal", "stock-low", "stock-warning");
                if (currentStock <= 5 && currentStock > 0) {
                    stockText.getStyleClass().add("stock-low");
                } else if (currentStock == 0) {
                    stockText.getStyleClass().add("stock-warning");
                } else {
                    stockText.getStyleClass().add("stock-normal");
                }

                Button addButton = (Button) bottomRow.getChildren().get(1);
                if (currentStock == 0) {
                    addButton.setDisable(true);
                    addButton.setText("Stok Habis");
                    card.setOnMouseClicked(null);
                } else {
                    addButton.setDisable(false);
                    addButton.setText("Tambah");
                    card.setOnMouseClicked(e -> addToCart(product));
                }
                break;
            }
        }
    }

    private int getCartQuantity(String productId) {
        for (CartItem item : cartItems) {
            if (item.getProductId().equals(productId)) {
                return item.getQuantity();
            }
        }
        return 0;
    }

    private void removeFromCart(CartItem item) {
        cartItems.remove(item);
        updateCartSummary();

        for (Produk product : products) {
            if (product.getProdukId().equals(item.getProductId())) {
                updateProductCardStock(product);
                break;
            }
        }
    }

    private void updateCartSummary() {
        int totalItems = 0;
        double totalPrice = 0;

        for (CartItem item : cartItems) {
            totalItems += item.getQuantity();
            totalPrice += item.getSubtotal();
        }

        itemCountLabel.setText("(" + totalItems + " items)");
        totalItemsLabel.setText(String.valueOf(totalItems));
        totalPriceLabel.setText(Currency.formatRupiah(totalPrice));

        if (!cashField.getText().isEmpty()) {
            try {
                double cash = Double.parseDouble(cashField.getText().replaceAll("[^\\d]", ""));
                double change = cash - totalPrice;
                changeLabel.setText(Currency.formatRupiah(Math.max(0, change)));
            } catch (NumberFormatException e) {
                changeLabel.setText("Rp 0");
            }
        }
    }

    private void setupEventHandlers() {
        clearCartButton.setOnAction(e -> {
            Stage primaryStage = (Stage) clearCartButton.getScene().getWindow();
            AlertController alert = Model.getInstance().getViewsFactory().showAlert(primaryStage);
            alert.setAlertType(AlertController.AlertType.CONFIRMATION);
            alert.setMessage("Apakah Anda yakin ingin mengosongkan keranjang belanja?");
            alert.setButtonText("Ya", "Tidak");

            alert.getPrimaryButton().setOnAction(ev -> {
                Stage stg = (Stage) alert.getPrimaryButton().getScene().getWindow();
                cartItems.clear();
                updateCartSummary();
                try {
                    loadProductCards();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                stg.close();
            });

            alert.getSecondaryButton().setOnAction(ev -> {
                Stage stg = (Stage) alert.getSecondaryButton().getScene().getWindow();
                stg.close();
            });
        });

        processPaymentButton.setOnAction(e -> {
            if (cartItems.isEmpty()) {
                showAlert("Keranjang belanja masih kosong.", AlertController.AlertType.WARNING);
                return;
            }

            try {
                double cash = Double.parseDouble(cashField.getText().replaceAll("[^\\d]", ""));
                double total = getTotalPrice();

                if (cash < total) {
                    showAlert("Jumlah uang tunai kurang dari total harga.", AlertController.AlertType.ERROR);
                    return;
                }

                try {
                    processPayment();
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }

            } catch (NumberFormatException e1) {
                showAlert("Masukkan jumlah uang tunai yang valid.", AlertController.AlertType.ERROR);
            }
        });

        cashField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                cashField.setText(newValue.replaceAll("[^\\d]", ""));
            }
            updateCartSummary();
        });
    }

    private double getTotalPrice() {
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getSubtotal();
        }
        return total;
    }

    private void processPayment() throws SQLException {
        saveTransaction();

        showAlert("Transaksi berhasil diproses", AlertController.AlertType.SUCCESS);

        cartItems.clear();
        updateCartSummary();
        cashField.clear();
        changeLabel.setText("Rp 0");
        loadProductCards();
    }

    // TODO save to database
    private void saveTransaction() throws SQLException {
        double total = getTotalPrice();
        String userId = Model.getInstance().getAuthFactory().getCurrentUser().getUserId();
        String transactionId = TransactionRepository.saveTransaction(userId, total);

        for (CartItem item : cartItems) {
            for (Produk product : products) {
                if (product.getProdukId().equals(item.getProductId())) {
                    product.setStok(product.getStok() - item.getQuantity());
                    TransactionRepository.detailTransaction(
                            transactionId,
                            item.getProductId(),
                            item.getQuantity(),
                            item.getPrice(),
                            item.getSubtotal());
                    ProductRepository.editStock(item.getProductId(), product.getStok());
                    break;
                }
            }
        }
    }

    private void filterProducts(String searchTerm) {
        productGrid.getChildren().clear();

        for (Produk product : products) {
            if (searchTerm == null || searchTerm.isEmpty() ||
                    product.getNamaProduk().toLowerCase().contains(searchTerm.toLowerCase()) ||
                    product.getKategoriProduk().toLowerCase().contains(searchTerm.toLowerCase())) {
                createProdukCard(product);
            }
        }
    }

    private void showAlert(String content, AlertController.AlertType type) {
        ShowAlert.alert(content, primaryStage, type);
    }

    public void setPrimaryStage() {
        primaryStage = (Stage) productGrid.getScene().getWindow();
    }

    private void logout() {
        logout_btn.setOnAction(e -> {
            Model.getInstance().getAuthFactory().logout();
            Model.getInstance().getViewsFactory().closeStage((Stage) logout_btn.getScene().getWindow());
            Model.getInstance().getViewsFactory().showLoginView();
        });
    }
}