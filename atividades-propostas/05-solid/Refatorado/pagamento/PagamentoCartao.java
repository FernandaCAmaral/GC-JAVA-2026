package Refatorado.pagamento;

public class PagamentoCartao implements MeioDePagamento {
    private String numeroCartao;
    private int parcelas;

    public PagamentoCartao(String numeroCartao, int parcelas) {
        this.numeroCartao = numeroCartao;
        this.parcelas = parcelas;
    }

    @Override
    public void pagar(double valor) {
        System.out.println("Cobrando R$ " + valor + " no cartão " + numeroCartao + " em " + parcelas + "x");
    }
}
