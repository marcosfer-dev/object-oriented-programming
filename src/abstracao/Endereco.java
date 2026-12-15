package abstracao;

public abstract class Endereco {
    private String rua;
    private String cidade;
    private String numero;
    private String estado;
    private String cep;

    public Endereco(String cep, String estado, String numero, String cidade, String rua) {
        this.cep = cep;
        this.estado = estado;
        this.numero = numero;
        this.cidade = cidade;
        this.rua = rua;
    }

    public Endereco(String cep, String estado, String cidade, String rua) {
        this.cep = cep;
        this.estado = estado;
        this.cidade = cidade;
        this.rua = rua;
    }

    public Endereco() {
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    private void mostrarEndereco() {
        System.out.println("Endreço: " + rua + ", " + cidade + ", " + numero + ", " + estado + ", " + cep);
    }
}
