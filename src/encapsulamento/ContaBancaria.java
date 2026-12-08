package encapsulamento;

public class ContaBancaria {
    //Atributos
    private String titular;
    private double saldo;

    //Construtor

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public ContaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }

    public ContaBancaria() {
    }

    //Getter

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    //Setter

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
