module com.example.gestorempleados {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.gestorempleados to javafx.fxml;
    exports com.example.gestorempleados;
}