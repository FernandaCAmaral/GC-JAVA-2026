package Refatorado;

import Refatorado.model.Pedido;
import Refatorado.model.PedidoDigital;
import Refatorado.notificacao.ServicoEmailSMTP;
import Refatorado.pagamento.MeioDePagamento;
import Refatorado.pagamento.PagamentoBoleto;
import Refatorado.pagamento.PagamentoCartao;
import Refatorado.pagamento.PagamentoPix;
import Refatorado.repository.BancoDeDadosMySQL;
import Refatorado.service.ProcessadorDePedidos;

public class SistemaPedidosBom {
    public static void main(String[] args) {
        ProcessadorDePedidos processador = new ProcessadorDePedidos(new BancoDeDadosMySQL(), new ServicoEmailSMTP());

        Pedido pedido1 = new Pedido("VIP", "ana@email.com");
        pedido1.adicionarItem(100.0);
        processador.processar(pedido1);

        Pedido pedido2 = new PedidoDigital("COMUM", "carlos@email.com");
        pedido2.adicionarItem(50.0);
        processador.processar(pedido2);

        Pedido pedido3 = new Pedido("FUNCIONARIO", "bia@email.com");
        pedido3.adicionarItem(75.0);
        processador.processar(pedido3);

        MeioDePagamento pagamento1 = new PagamentoCartao("1234 5678 9012 3456", 3);
        pagamento1.pagar(pedido1.getValorFinal());

        MeioDePagamento pagamento2 = new PagamentoPix();
        pagamento2.pagar(pedido2.getValorFinal());

        MeioDePagamento pagamento3 = new PagamentoBoleto("123.456.789-00");
        pagamento3.pagar(pedido3.getValorFinal());
    }
}

