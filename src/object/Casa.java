package object;

public class Casa {
    public static void main() {
        //Create object house
        PlantaCasa casa = new PlantaCasa();

        //Inicializando os atributos
        casa.numeroBanheiro = 2;
        casa.numeroQuartos = 3;
        casa.metragem = 70;
        casa.material = "Tijolo";
        casa.cor = "Cinza";

        casa.construir();

        casa.pintar();
    }
}
