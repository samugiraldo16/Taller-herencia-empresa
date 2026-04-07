package co.edu.uniquindio.poo;

import java.util.ArrayList;

public class Empresa {

    private String nit;
    private String nombre;

    private ArrayList<Empleado> listEmpleados;

    public Empresa(String nit, String nombre, ArrayList<Empleado> listEmpleados) {
        this.nit = nit;
        this.nombre = nombre;
        this.listEmpleados = listEmpleados;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Empleado> getListEmpleados() {
        return listEmpleados;
    }

    public void setListEmpleados(ArrayList<Empleado> listEmpleados) {
        this.listEmpleados = listEmpleados;
    }
}
