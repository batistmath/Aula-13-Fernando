package com.stream.assinatura.model;

public class AssinaturaBase implements Assinatura {
    public String getDescricao() {
        return "- Assinatura Base (1 Dispositivo)";
    }

    public double getPreco() {
        return 9.99;
    }
}