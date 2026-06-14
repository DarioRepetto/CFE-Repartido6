package Ejercicio5;

public class Motocicleta extends Vehiculo {
    private boolean tieneSidecar;

    public Motocicleta(String marca, String modelo, int año, boolean tieneSidecar) {
        super(marca, modelo, año);
        this.tieneSidecar = tieneSidecar;
    }

    public Motocicleta(String marca, String modelo, int año) {
        super(marca, modelo, año);
        this.tieneSidecar = false; // valor por defecto
    }


    public int velocidadMaxima() {
        return 120;
    }
}