package com.example.gestorempleados;

import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class EmpleadoItemControlador {
    @FXML private Text nombre;
    @FXML private Text departamento;
    @FXML private Text fecha;
    @FXML private Text email;
    @FXML private Text telefono;
    @FXML private Text puesto;

    public void setEmpleado(Empleado empleado) { // Inserta los datos de los empleados a la interfaz
        nombre.setText(empleado.getNombre());
        departamento.setText(empleado.getDepartamento());
        fecha.setText(empleado.getFecha());
        email.setText(empleado.getEmail());
        telefono.setText(empleado.getTelefono());
        puesto.setText(empleado.getPuesto());
    }
}
