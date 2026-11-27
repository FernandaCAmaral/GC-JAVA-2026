package Refatorado.pagamento;

public class PagamentoPix implements MeioDePagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("QR Code PIX gerado para R$ " + valor);
    }

}
