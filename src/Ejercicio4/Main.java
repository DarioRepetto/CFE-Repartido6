package Ejercicio4;

public class Main {
    public static void main(String[] args) {
        // Arreglo de tipo Animal
        Animal[] animales = new Animal[4];
        animales[0] = new Perro("Firulais");
        animales[1] = new Gato("Michi");
        animales[2] = new Perro("Rex");
        animales[3] = new Gato("Luna");

        // Recorrer el arreglo y usar polimorfismo
        for (Animal a : animales) {
            a.hacerSonido(); // Llama al método correcto según el tipo real del objeto
        }
    }
}
