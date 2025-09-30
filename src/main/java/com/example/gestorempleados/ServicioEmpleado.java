package com.example.gestorempleados;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
import java.util.ArrayList;

public class ServicioEmpleado {
    ConectorSQL ejecutarConexion = new ConectorSQL();
    Connection conectarDB = ejecutarConexion.getConexionDB();

    public ArrayList<Empleado> descargarEmpleados() {
        ArrayList<Empleado> empleadosLista = new ArrayList<>(); // ArrayList generada por cada vez que se ejecuta el método.
        String querySQL = "SELECT * FROM empleados"; // Consulta SQL

        try {
            Statement statement = conectarDB.createStatement();
            ResultSet resultadoQuery = statement.executeQuery(querySQL);
            while(resultadoQuery.next()) { // Itera los resultados de la Query
                String nombreEmpleado = resultadoQuery.getString("nombre");
                String departamentoEmpleado = resultadoQuery.getString("departamento");
                String fechaEmpleado = resultadoQuery.getString("fecha");
                String emailEmpleado = resultadoQuery.getString("email");
                String telefonoEmpleado = resultadoQuery.getString("telefono");
                String puestoEmpleado = resultadoQuery.getString("puesto");

                empleadosLista.add(new Empleado(nombreEmpleado, departamentoEmpleado, fechaEmpleado, emailEmpleado, telefonoEmpleado, puestoEmpleado)); // Añade el nuevo empleado al ArrayList
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return empleadosLista; // Devuelve el ArrayList una vez completada la iteraión sobre el
    }
}
