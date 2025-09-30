package com.example.gestorempleados;

public class Empleado {
    String nombre;
    String departamento;
    String fecha;
    String email;
    String telefono;
    String puesto;

    public Empleado(String nombre, String departamento, String fecha, String email, String telefono, String puesto) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.fecha = fecha;
        this.email = email;
        this.telefono = telefono;
        this.puesto = puesto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
}
