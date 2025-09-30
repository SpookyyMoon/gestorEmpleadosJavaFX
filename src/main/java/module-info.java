module com.example.gestorempleados {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;
    requires java.sql;
    requires mysql.connector.j;
    requires javafx.base;


    opens com.example.gestorempleados to javafx.fxml;
    exports com.example.gestorempleados;
}