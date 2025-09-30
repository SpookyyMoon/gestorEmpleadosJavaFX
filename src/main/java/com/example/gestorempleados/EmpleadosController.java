package com.example.gestorempleados;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

public class EmpleadosController {
    private Stage stage;
    private Scene scene;
    @FXML
    private VBox contenedorEmpleados;

    ServicioEmpleado servicioEmpleado = new ServicioEmpleado();

    @FXML
    public void initialize() throws IOException {
        ArrayList<Empleado> listaEmpleados = servicioEmpleado.descargarEmpleados();
        for(Empleado empleado: listaEmpleados) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("templateEmpleado.fxml"));
            Pane paneEmpleado = loader.load();

            EmpleadoItemControlador controlador = loader.getController();
            controlador.setEmpleado(empleado); // Obtiene el controlador y le pasa los daots

            VBox.setMargin(paneEmpleado, new Insets(10, 10, -8, 10)); // Margen entre empleados
            contenedorEmpleados.getChildren().add(paneEmpleado);
        }
    }

    public void botonContrataciones(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("contrataciones.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void botonPanel(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("hello-view.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}