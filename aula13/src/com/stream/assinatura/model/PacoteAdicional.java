package com.stream.assinatura.model;

public enum PacoteAdicional {
    MULTI_DISPOSITIVO("Pacote 1: Vários Dispositivos", 19.99),
    FRETE_GRATIS("Pacote 2: Frete Grátis em Produtos", 9.99),
    CAIXA_SURPRESA("Pacote 3: Caixa Surpresa", 29.99),
    CARTAO_PLATINUM("Pacote 4: Cartão Platinum", 49.99),
    CASH_BACK("Pacote 5: Compra com Cash Back", 19.99);

    private final String nome;
    private final double valor;

    PacoteAdicional(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }
}