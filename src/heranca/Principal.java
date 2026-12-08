package heranca;

public class Principal {
    public static void main() {

        Cachorro cachorro = new Cachorro();
        cachorro.latir();
        cachorro.comer("Ração");
        cachorro.beberAgua();
        cachorro.dormir();

        Galinha galinha = new Galinha();
        galinha.ciscar();
        galinha.comer("Grão de Milho");

    }
}
