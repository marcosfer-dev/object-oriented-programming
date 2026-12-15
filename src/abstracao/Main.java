package abstracao;

public class Main {
    public static void main(String[] args) {
        Funcionario joao = new Funcionario("Rua das Flores", "São Paulo", "1542", "SP", "9854596-080", "João Paulo da Silva", "00025487565", "Vendedor");
        Cliente joana = new Cliente("Rua das Rosas", "Rio de Janeiro", "RJ", "55487568-080", "Joana Almeida", "00054856520");

        System.out.println(joao);
        System.out.println(joana);
    }
}
