package com.gstock.controllers.owner;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import com.gstock.controllers.AlertController;
import com.gstock.controllers.AlertController.AlertType;
import com.gstock.models.Model;
import com.gstock.models.User;
import com.gstock.repository.UserRepository;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Callback;

public class OwnerProfileController implements Initializable {

    @FXML
    private Text owner_name;

    @FXML
    private TextField f_username;

    @FXML
    private ChoiceBox<String> c_role;

    @FXML
    private Button add_btn;

    @FXML
    private TableView<User> tb_user;

    @FXML
    private TableColumn<User, String> col_userId;

    @FXML
    private TableColumn<User, String> col_username;

    @FXML
    private TableColumn<User, String> col_role;

    @FXML
    private TableColumn<User, Void> col_action;

    @FXML
    private ObservableList<User> userData;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        owner_name.setText(Model.getInstance().getAuthFactory().getCurrentUser().getUsername());

        ObservableList<String> items = FXCollections.observableArrayList("Owner", "Kasir");
        c_role.setItems(items);
        c_role.getSelectionModel().select(0);

        col_userId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        col_username.setCellValueFactory(new PropertyValueFactory<>("username"));
        col_role.setCellValueFactory(new PropertyValueFactory<>("role"));

        try {
            userData = FXCollections.observableArrayList(UserRepository.findAll());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        tb_user.setItems(userData);

        Callback<TableColumn<User, Void>, TableCell<User, Void>> cellFactory = new Callback<TableColumn<User, Void>, TableCell<User, Void>>() {
            @Override
            public TableCell<User, Void> call(final TableColumn<User, Void> param) {
                final TableCell<User, Void> cell = new TableCell<User, Void>() {
                    final FontAwesomeIconView deleteIcon = new FontAwesomeIconView(FontAwesomeIcon.TRASH);
                    {
                        deleteIcon.getStyleClass().add("delete-icon");
                        deleteIcon.setOnMouseClicked(event -> {
                            Stage primaryStage = (Stage) deleteIcon.getScene().getWindow();
                            User user = getTableView().getItems().get(getIndex());

                            AlertController alert = Model.getInstance().getViewsFactory().showAlert(primaryStage);
                            alert.setMessage("Apakah anda ingin menghapus data user " + user.getUsername() + " ?");
                            alert.setAlertType(AlertType.CONFIRMATION);
                            alert.setButtonText("YA", "TIDAK");

                            alert.getPrimaryButton().setOnAction(ev -> {
                                Stage stg = (Stage) alert.getPrimaryButton().getScene().getWindow();
                                getTableView().getItems().remove(user);
                                try {
                                    UserRepository.remove(user.getUserId());
                                } catch (SQLException e) {
                                    e.printStackTrace();
                                }
                                stg.close();
                            });

                            alert.getSecondaryButton().setOnAction(ev -> {
                                Stage stg = (Stage) alert.getSecondaryButton().getScene().getWindow();
                                stg.close();
                            });
                        });
                    }

                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(deleteIcon);
                        }
                    }
                };
                return cell;
            }
        };

        col_action.setCellFactory(cellFactory);

        add_btn.setOnAction(e -> {
            Stage primaryStage = (Stage) add_btn.getScene().getWindow();
            AlertController alert = Model.getInstance().getViewsFactory().showAlert(primaryStage);

            alert.setAlertType(AlertType.SUCCESS);
            alert.setMessage("User baru berhasil ditambahkan!");

            alert.getPrimaryButton().setOnAction(ev -> {
                Stage stg = (Stage) alert.getPrimaryButton().getScene().getWindow();
                try {

                    UserRepository.add(f_username.getText(), c_role.getValue());
                    userData = FXCollections.observableArrayList(UserRepository.findAll());
                    tb_user.setItems(userData);

                    f_username.clear();
                    c_role.getSelectionModel().select(0);

                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
                stg.close();
            });

        });
    }

}
