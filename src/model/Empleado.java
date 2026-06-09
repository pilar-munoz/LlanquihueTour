package model;

public class Empleado extends Persona{
    private String idEmpleado;

    public Empleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Empleado(String nombre, String apellido, String rut, Direccion domicilio, String idEmpleado) {
        super(nombre, apellido, rut, domicilio);
        this.idEmpleado = idEmpleado;
    }
    public Empleado() {}

    @Override
    public String toString() {
        return super.toString() + " | ID empleado:  " + idEmpleado;
    }
}
