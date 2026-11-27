package Refatorado.service;

import Refatorado.model.Pedido;
import Refatorado.notificacao.Notificador;
import Refatorado.repository.RepositorioDePedidos;

public class ProcessadorDePedidos {
    private RepositorioDePedidos banco;
    private Notificador email;

    public ProcessadorDePedidos(RepositorioDePedidos banco, Notificador email) {
        this.banco = banco;
        this.email = email;
    }

    public void processar(Pedido pedido) {
        double valorTotal = pedido.calcularTotal();

        valorTotal = valorTotal * (1 - pedido.getPercentualDesconto());

        pedido.setValorFinal(valorTotal);

        banco.salvar(pedido);

        email.enviarConfirmacao(pedido.getEmailCliente(), "Pedido confirmado no valor de R$ " + valorTotal);
    }
}
