package Refatorado.pagamento;

public class PagamentoBoleto implements MeioDePagamento {
    private String cpf;

    public PagamentoBoleto(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Boleto de R$ " + valor + " gerado para o CPF " + cpf);
    }
}
