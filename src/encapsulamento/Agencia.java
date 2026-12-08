package encapsulamento;

public class Agencia {
    public static void main() {
        ContaBancaria minhaConta = new ContaBancaria("Fernando", 500);
        minhaConta.setTitular("João");
        minhaConta.setSaldo(minhaConta.getSaldo() + 500);

        String titularConta = minhaConta.getTitular();
        double saldoFinal = minhaConta.getSaldo();

        System.out.println("O titular da conta é: " + titularConta + " e o saldo final é: " + saldoFinal);
     }
}
