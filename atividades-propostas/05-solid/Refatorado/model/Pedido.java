package Refatorado.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String tipoCliente;
    private String emailCliente;
    private List<Double> itens = new ArrayList<>();
    private double valorFinal;

    public Pedido(String tipoCliente, String emailCliente) {
        this.tipoCliente = tipoCliente.toUpperCase();
        this.emailCliente = emailCliente;
    }

    public void adicionarItem(double preco) {
        itens.add(preco);
    }

    public double calcularTotal() {
        double soma = 0;
        for (Double preco : itens) {
            soma += preco;
        }
        return soma + calcularFrete();
    }

    public double calcularFrete() {
        return 25.00;
    }

    public double getPercentualDesconto() {
        switch (tipoCliente) {
            case "COMUM":
                return 0.05;
            case "VIP":
                return 0.20;
            case "FUNCIONARIO":
                return 0.50;
            default:
                return 0;
        }
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }
}
