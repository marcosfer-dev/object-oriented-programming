package execao.exercicios;

import java.util.Scanner;

public class Ex1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            try {
                int a = sc.nextInt();
                int b = sc.nextInt();
                int resultado = a / b;
                System.out.println("Resultado: " + resultado);
            } catch (ArithmeticException e) {
                System.out.println("Divisor não pode ser zero!");
            }

        sc.close();
    }
}
