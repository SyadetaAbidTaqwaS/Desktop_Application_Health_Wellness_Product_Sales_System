module com.fittfab {
    requires transitive javafx.controls;
    requires javafx.fxml;
    requires de.jensd.fx.glyphs.fontawesome;
    requires transitive java.sql;
    requires transitive javafx.graphics;
    requires javafx.base;

    opens com.gstock to javafx.fxml;
    opens com.gstock.controllers to javafx.fxml;
    opens com.gstock.controllers.owner to javafx.fxml;
    opens com.gstock.models to javafx.base;
    opens com.gstock.controllers.kasir to javafx.fxml;

    exports com.gstock;
    exports com.gstock.controllers;
    exports com.gstock.controllers.owner;
    exports com.gstock.controllers.kasir;
    exports com.gstock.utils;
    exports com.gstock.models;
    exports com.gstock.repository;
    exports com.gstock.views;
}
