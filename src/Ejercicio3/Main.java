package Ejercicio3;

public class Main {
    public static void main(String[] args) {
        Conversor conversor = new Conversor();

        // Convertir metros a centímetros
        double metros = 1.75;
        double centimetros = conversor.convertir(metros);
        System.out.println(metros + " metros = " + centimetros + " centímetros");

        // Convertir kilogramos a gramos
        double kilos = 83.5;
        double gramos = conversor.convertir(kilos, "peso");
        System.out.println(kilos + " kilogramos = " + gramos + " gramos");

        // Convertir Celsius a Fahrenheit
        double celsius = 28;
        double fahrenheit = conversor.convertir(celsius, true);
        System.out.println(celsius + " °C = " + fahrenheit + " °F");
    }
}
