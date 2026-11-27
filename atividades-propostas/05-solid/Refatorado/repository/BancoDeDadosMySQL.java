package Refatorado.repository;

import Refatorado.model.Pedido;

public class BancoDeDadosMySQL implements RepositorioDePedidos {
    @Override
    public void salvar(Pedido p) {
        System.out.println("Salvando pedido no MySQL...");
    }
}
