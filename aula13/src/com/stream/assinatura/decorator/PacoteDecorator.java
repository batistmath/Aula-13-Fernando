package com.stream.assinatura.decorator;

import com.stream.assinatura.model.Assinatura;
import com.stream.assinatura.model.PacoteAdicional;

public class PacoteDecorator implements Assinatura {
    private Assinatura assinaturaWrapper;
    private PacoteAdicional pacote;

    public PacoteDecorator(Assinatura assinatura, PacoteAdicional pacote) {
        this.assinaturaWrapper = assinatura;
        this.pacote = pacote;
    }

    public String getDescricao() {
        return assinaturaWrapper.getDescricao() + "\n- " + pacote.getNome();
    }

    public double getPreco() {
        return assinaturaWrapper.getPreco() + pacote.getValor();
    }
}