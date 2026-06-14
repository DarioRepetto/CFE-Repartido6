package Ejercicio2;

public class Main {
    public static void main(String[] args) {
        // Empleado con constructor sin parámetros
        Empleado empleado1 = new Empleado();
        empleado1.mostrarSueldo();

        // Empleado con nombre y sueldoBase
        Empleado empleado2 = new Empleado("Ana", 30000);
        empleado2.mostrarSueldo();

        // Empleado con nombre, sueldoBase y horasExtras
        Empleado empleado3 = new Empleado("Carlos", 28000, 10);
        empleado3.mostrarSueldo();
    }
}
