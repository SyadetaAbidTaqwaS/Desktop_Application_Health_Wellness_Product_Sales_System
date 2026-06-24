package com.gstock.controllers;

import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.text.Text;

public class AlertController {

    @FXML
    private FontAwesomeIconView alert_icon;
    @FXML
    private Text titleText;
    @FXML
    private Text subtitleText;
    @FXML
    private Text messageText;
    @FXML
    private Button primaryButton;
    @FXML
    private Button secondaryButton;

    public enum AlertType {
        WARNING, INFO, SUCCESS, ERROR, CONFIRMATION
    }

    public void setAlertType(AlertType confirmation) {
        // Clear existing styles
        alert_icon.getStyleClass().removeAll("warning-icon", "info-icon", "success-icon", "error-icon");

        switch (confirmation) {
            case WARNING:
                alert_icon.getStyleClass().add("warning-icon");
                alert_icon.setGlyphName("EXCLAMATION");
                titleText.setText("Peringatan");
                break;

            case INFO:
                alert_icon.getStyleClass().add("info-icon");
                alert_icon.setGlyphName("INFO_CIRCLE");
                titleText.setText("Informasi");
                break;

            case SUCCESS:
                alert_icon.getStyleClass().add("success-icon");
                alert_icon.setGlyphName("CHECK");
                titleText.setText("Berhasil");
                break;

            case ERROR:
                alert_icon.getStyleClass().add("error-icon");
                alert_icon.setGlyphName("TIMES_CIRCLE");
                titleText.setText("Kesalahan");
                break;

            case CONFIRMATION:
                alert_icon.getStyleClass().add("info-icon");
                alert_icon.setGlyphName("INFO_CIRCLE");
                titleText.setText("Konfirmasi");
                secondaryButton.setVisible(true);
                break;
        }
    }

    public void setMessage(String message) {
        messageText.setText(message);
    }

    public void setMessageWrappingWidth(double width) {
        messageText.setWrappingWidth(width);
    }

    public void setButtonText(String primaryText, String secondaryText) {
        primaryButton.setText(primaryText);
        if (secondaryText != null) {
            secondaryButton.setText(secondaryText);
            secondaryButton.setVisible(true);
        }
    }

    public Button getPrimaryButton() {
        return primaryButton;
    }

    public Button getSecondaryButton() {
        return secondaryButton;
    }
}