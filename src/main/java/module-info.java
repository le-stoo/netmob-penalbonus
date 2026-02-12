module com.example.netmob_penalbonus {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;
    requires transitive java.sql;

    opens controlers to javafx.fxml;
    exports controlers;
    exports utils;
    exports entities;
    exports services;
}