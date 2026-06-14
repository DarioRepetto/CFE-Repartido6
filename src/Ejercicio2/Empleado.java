package Ejercicio2;

public class Empleado {
    // Atributos privados
    private String nombre;
    private double sueldoBase;
    private int horasExtras;

    // Constructor sin parámetros
    public Empleado() {
        this.nombre = "Sin nombre";
        this.sueldoBase = 0.0;
        this.horasExtras = 0;
    }

    // Constructor que recibe nombre y sueldoBase
    public Empleado(String nombre, double sueldoBase) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.horasExtras = 0;
    }

    // Constructor que recibe los tres atributos
    public Empleado(String nombre, double sueldoBase, int horasExtras) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.horasExtras = horasExtras;
    }

    // Método para calcular el sueldo total
    public double calcularSueldoTotal() {
        return sueldoBase + (250 * horasExtras);
    }

    // Método para mostrar el resultado
    public void mostrarSueldo() {
        System.out.println("Empleado: " + nombre);
        System.out.println("Sueldo Total: $" + calcularSueldoTotal());
        System.out.println("-------------------------");
    }
}

