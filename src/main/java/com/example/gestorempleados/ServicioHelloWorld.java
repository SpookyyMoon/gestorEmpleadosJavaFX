package com.example.gestorempleados;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ServicioHelloWorld {

    ConectorSQL ejecutarConexion = new ConectorSQL();
    Connection conectarDB = ejecutarConexion.getConexionDB();

    public String conteoEmpleados() {
        int empleadosTotales = 0;
        String querySQL = "SELECT COUNT(*) FROM empleados"; // Consulta SQL

        try {
            Statement statement = conectarDB.createStatement();
            ResultSet resultadoQuery = statement.executeQuery(querySQL);
            if (resultadoQuery.next()) {
                empleadosTotales = resultadoQuery.getInt(1);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return String.valueOf(empleadosTotales); // Devuelve el conteo de empleados
    }

    public String conteoDepartamentos() {
        int departamentosTotales = 0;
        String querySQL = "SELECT COUNT(distinct departamento) FROM empleados"; // Consulta SQL

        try {
            Statement statement = conectarDB.createStatement();
            ResultSet resultadoQuery = statement.executeQuery(querySQL);
            if (resultadoQuery.next()) {
                departamentosTotales = resultadoQuery.getInt(1);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return String.valueOf(departamentosTotales); // Devuelve el conteo de empleados
    }
}
