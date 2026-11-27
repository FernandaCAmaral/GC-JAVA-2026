package pessoas;

public class PessoaSimples implements Pessoa {
    private String cpf;
    private String nome;

    public PessoaSimples(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }

    @Override
    public String getCPF() {
        return cpf;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome + " | CPF: " + cpf;
    }
}
