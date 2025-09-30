package com.example.gestorempleados;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import javafx.scene.text.Text;

public class HelloController {

    private Stage stage;
    private Scene scene;
    @FXML private Text empleadosTotales;
    @FXML private Text departamentosTotales;
    @FXML
    private HBox contenedorEmpleadosHello;

    ServicioHelloWorld servicioHelloWorld = new ServicioHelloWorld();
    ServicioEmpleado servicioEmpleado = new ServicioEmpleado();

    @FXML
    public void initialize() throws IOException {
        actualizarConteo();
        ArrayList<Empleado> listaEmpleados = servicioEmpleado.descargarEmpleados();
        for(Empleado empleado: listaEmpleados) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("templateEmpleadoCard.fxml"));
            Pane paneEmpleado = loader.load();

            EmpleadoItemControlador controlador = loader.getController();
            controlador.setEmpleado(empleado); // Obtiene el controlador y le pasa los daots

            HBox.setMargin(paneEmpleado, new Insets(0, 30, 0, 30)); // Margen entre empleados
            contenedorEmpleadosHello.getChildren().add(paneEmpleado);
        }
    }

    private void actualizarConteo() {
        empleadosTotales.setText(servicioHelloWorld.conteoEmpleados());
        departamentosTotales.setText(servicioHelloWorld.conteoDepartamentos());
    }

    public void botonEmpleados(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("empleados.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void botonContrataciones(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("contrataciones.fxml")));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public HBox getContenedorEmpleadosHello() {
        return contenedorEmpleadosHello;
    }

    public void setContenedorEmpleadosHello(HBox contenedorEmpleadosHello) {
        this.contenedorEmpleadosHello = contenedorEmpleadosHello;
    }
}