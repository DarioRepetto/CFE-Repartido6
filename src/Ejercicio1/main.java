package Ejercicio1;

public class main {
    public static void main(String[] args) {
        // Usando constructor sin parámetros
        Ejercicio1.Producto producto1 = new Ejercicio1.Producto();
        System.out.println("Producto creado con constructor sin parámetros:");
        producto1.mostrarInfo();

        // Usando constructor con nombre y precio
        Ejercicio1.Producto producto2 = new Ejercicio1.Producto("Camiseta", 450.0);
        System.out.println("Producto creado con constructor nombre y precio:");
        producto2.mostrarInfo();

        // Usando constructor con nombre, precio y stock
        Ejercicio1.Producto producto3 = new Ejercicio1.Producto("Zapatos", 1200.0, 15);
        System.out.println("Producto creado con constructor nombre, precio y stock:");
        producto3.mostrarInfo();
    }
}