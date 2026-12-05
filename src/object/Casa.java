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

        casa.mudarCorParede("Rosa");

        int resultado = casa.somarMetragrem();
        System.out.println(resultado);

        casa.alterarCaracteristicas(100, 2, 2, "Madeira");

        PlantaCasa casaVizinho = new PlantaCasa();

        casaVizinho.metragem = 200;
        casaVizinho.material = "Alvenaria";
        casaVizinho.numeroBanheiro = 1;
        casaVizinho.numeroQuartos = 1;
        casaVizinho.cor = "Amarela";

        casaVizinho.construir();
        casaVizinho.pintar();
    }
}
