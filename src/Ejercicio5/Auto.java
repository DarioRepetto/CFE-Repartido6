package Ejercicio5;

public class Auto extends Vehiculo {
    private int cantidadDePuertas;

    public Auto(String marca, String modelo, int año, int cantidadDePuertas) {
        super(marca, modelo, año);
        this.cantidadDePuertas = cantidadDePuertas;
    }

    public Auto(String marca, String modelo, int año) {
        super(marca, modelo, año);
        this.cantidadDePuertas = 4; // valor por defecto
    }
    public int velocidadMaxima() {
        return 180;
    }
}