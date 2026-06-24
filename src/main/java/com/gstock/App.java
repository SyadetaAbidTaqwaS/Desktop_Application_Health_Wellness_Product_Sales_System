package com.gstock;

import com.gstock.models.Model;

/**
 *
 * @author masami
 */

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Model.getInstance().getViewsFactory().showLoginView();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
