package execao.personalizada;

import java.util.Scanner;

public class VerficarCpf2 {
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
                throw new ConflictException("CPF já cadastrado " + cpf);
            } else {
                return "CPF válido, usuário cadastrado";
            }
        } catch (ConflictException e) {
            throw new ConflictException("CPF já cadastrado " + cpf);
        }
    }
}
