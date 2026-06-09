package model;

public class Persona {
    private String nombre;
    private String apellido;
    private String rut;
    private Direccion domicilio;

    public Persona() {
    }

    public Persona(String nombre, String apellido, String rut, Direccion domicilio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.domicilio = domicilio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public Direccion getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Direccion domicilio) {
        this.domicilio = domicilio;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", rut='" + rut + '\'' +
                ", domicilio=" + domicilio +
                '}';
    }
}
