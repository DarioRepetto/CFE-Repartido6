package Ejercicio5;

public class Main {
    public static void main(String[] args) {
        // Crear un arreglo de Vehículo con autos y motocicletas
        Vehiculo[] vehiculos = new Vehiculo[4];
        vehiculos[0] = new Auto("Toyota", "Corolla", 2020, 4);
        vehiculos[1] = new Motocicleta("Yamaha", "A1", 2022);
        vehiculos[2] = new Auto("Ford", "Fiesta", 2018);
        vehiculos[3] = new Motocicleta("Harley", "D", 2021, true);

        // Mostrar velocidad máxima usando polimorfismo
        for (Vehiculo v : vehiculos) {
            System.out.println(v.marca + " " + v.modelo + " (" + v.año + ")");
            System.out.println("Velocidad máxima: " + v.velocidadMaxima() + " km/h");
            System.out.println("-----------------------------");
        }
    }

}