package com.example.gestorempleados;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectorSQL {
    public Connection conexionDB;

    public Connection getConexionDB(){
        String nombre = "gestorEmpleadosFX";
        String usuario = "clase";
        String contrasena = "aulaEstudio123";
        String url = "jdbc:mysql://localhost/" + nombre;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexionDB = DriverManager.getConnection(url, usuario, contrasena);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return conexionDB;
    }
}
