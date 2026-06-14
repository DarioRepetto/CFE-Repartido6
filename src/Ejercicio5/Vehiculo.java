package Ejercicio5;

public class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int año;

    public Vehiculo(String marca, String modelo, int año) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
    }

    // Método a sobrescribir
    public int velocidadMaxima() {
        return 100;
    }
}
