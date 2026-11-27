package Refatorado.model;

public class PedidoDigital extends Pedido {

    public PedidoDigital(String tipoCliente, String emailCliente) {
        super(tipoCliente, emailCliente);
    }

    @Override
    public double calcularFrete() {
        return 0; // produto digital não tem frete
    }
}
