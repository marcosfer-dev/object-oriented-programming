package polimorfismo.sobrescrita;

public class Main {
    public static void main() {
        Cachorro animal1 = new Cachorro();
        Animal animal2 = new Gato();


        animal1.emitirSom();
        animal2.emitirSom();
    }
}
