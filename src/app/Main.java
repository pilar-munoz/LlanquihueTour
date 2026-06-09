package app;

import model.Direccion;
import model.Empleado;
import model.Persona;

import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        // 1. Direcciones
        Direccion d1 = new Direccion("Calle Inventada", "Llanquihue");
        Direccion d2 = new Direccion("Calle Inventada", "Llanquihue");

        // 2. Objetos
            // clientes (c-n)
            // empleado (e-n)
        Persona c1 = new Persona("Pilar", "Muñoz", "11.111.111-K", d1);
        Empleado e1 = new Empleado("NombreEmpleado", "ApellidoEmpleado", "11.000.000-K", d2, "S1451SM");

        // 3. Mostrar data en pantalla
        System.out.println("---Llanquihue Tour---");
        System.out.println(c1.toString());
        System.out.println(e1.toString());

    }
}
