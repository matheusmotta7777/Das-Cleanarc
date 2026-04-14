package com.domain;

public class Frete {

    private static final double VALOR_BASE_FRETE = 10.0;
    private static final double VALOR_MINIMO_FRETE = 15.0;
    private static final double FATOR_DESCONTO_CLIENTE_VIP = 0.8;
    private static final double TAXA_POR_KM = 0.5;

    private final double pesoProduto;
    private final double distanciaEntrega;
    private final String tipoCliente;

    public Frete(double pesoProduto, double distanciaEntrega, String tipoCliente) {
        validarParametros(pesoProduto, distanciaEntrega);
        this.pesoProduto = pesoProduto;
        this.distanciaEntrega = distanciaEntrega;
        this.tipoCliente = tipoCliente;
    }

    private void validarParametros(double pesoProduto, double distanciaEntrega) {
        if (pesoProduto <= 0) {
            throw new IllegalArgumentException("Peso inválido");
        }
        if (distanciaEntrega <= 0) {
            throw new IllegalArgumentException("Distância inválida");
        }
    }

    public double calcularFrete() {
        double valorTotalFrete = VALOR_BASE_FRETE 
                + calcularCustoPorPeso() 
                + calcularCustoPorDistancia();

        valorTotalFrete = aplicarDescontoPorTipoCliente(valorTotalFrete);
        valorTotalFrete = garantirValorMinimo(valorTotalFrete);

        return Math.round(valorTotalFrete * 100.0) / 100.0;
    }

    private double calcularCustoPorPeso() {
        if (pesoProduto <= 1) return 5.0;
        if (pesoProduto <= 5) return 10.0;
        return 20.0;
    }

    private double calcularCustoPorDistancia() {
        return distanciaEntrega * TAXA_POR_KM;
    }

    private double aplicarDescontoPorTipoCliente(double valorAtual) {
        if ("VIP".equalsIgnoreCase(tipoCliente)) {
            return valorAtual * FATOR_DESCONTO_CLIENTE_VIP;
        }
        return valorAtual;
    }

    private double garantirValorMinimo(double valorAtual) {
        return Math.max(valorAtual, VALOR_MINIMO_FRETE);
    }

    public double getPesoProduto() {
        return pesoProduto;
    }

    public double getDistanciaEntrega() {
        return distanciaEntrega;
    }

    public String getTipoDoCliente() {
        return tipoCliente;
    }
}