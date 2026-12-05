package object;

public class PlantaCasa {
        //Atribute
        int metragem;
        int numeroQuartos;
        int numeroBanheiro;
        String cor;
        String material;

        public void construir() {
            System.out.println("Metragem " + metragem);
            System.out.println("Número de quartos " + numeroQuartos);
            System.out.println("Número de banheiros " + numeroBanheiro);
            System.out.println("Material " + material);
        }

        public void pintar() {
            System.out.println("Cor " + cor);
        }

        public void mudarCorParede(String novaCor) {
            cor=novaCor;
            pintar();
        }

        public int somarMetragrem() {
            return metragem * numeroBanheiro * numeroQuartos;
        }

        public void alterarCaracteristicas(int metros, int quartos, int banheiro, String mat) {
            metragem = metros;
            numeroQuartos = quartos;
            numeroBanheiro = banheiro;
            material = mat;
            construir();
        }
}