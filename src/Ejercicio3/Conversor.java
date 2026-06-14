package Ejercicio3;

public class Conversor {
    // Convertir metros a centímetros
    public double convertir(double metros) {
        return metros * 100;
    }

    // Convertir kilogramos a gramos, si el tipo es "peso"
    public double convertir(double kilogramos, String tipo) {
        if (tipo.equalsIgnoreCase("peso")) {
            return kilogramos * 1000;
        } else {
            System.out.println("Tipo no reconocido.");
            return -1; // valor inválido
        }
    }

    // Convertir Celsius a Fahrenheit si esTemperatura es true
    public double convertir(double temperatura, boolean esTemperatura) {
        if (esTemperatura) {
            return (temperatura * 9 / 5) + 32;
        } else {
            System.out.println("No se especificó que es una temperatura.");
            return -1;
        }
    }
}