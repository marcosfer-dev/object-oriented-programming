package execao.verificada.naoverificada;

import java.util.Scanner;

public class VerificarCpf {
    public static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o seu CPF: ");
        String verificaCPF = verificarCpf(scanner.nextLine());
        System.out.println(verificaCPF);

        scanner.close();
    }

    public static String verificarCpf(String cpf) {
        try {
            if (cpf.equals("000123450045")) {
                throw new RuntimeException("CPF já cadastrado " + cpf);
            } else {
                return "CPF válido, usuário cadastrado";
            }
        } catch (RuntimeException e) {
            throw new RuntimeException("CPF já cadastrado " + cpf);
        }
    }
}
