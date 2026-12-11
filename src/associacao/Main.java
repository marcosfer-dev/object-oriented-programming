package associacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main() {
        Carro fusca = new Carro(1300);

        fusca.msotrarCilindradas();

        Funcionario joao = new Funcionario("João");
        Funcionario joana = new Funcionario("Joana");
        Funcionario mateus = new Funcionario("Mateus");
        List<Funcionario> listaFuncionarios = new ArrayList<>();
        listaFuncionarios.add(joao);
        listaFuncionarios.add(joana);
        listaFuncionarios.add(mateus);

        Departamento ti = new Departamento("TI", listaFuncionarios);
        ti.mostrarFuncionarios();

        Departamento marketing = new Departamento("Marketing", Collections.emptyList());
    }
}
