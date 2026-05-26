package com.stream.assinatura.service;

import com.stream.assinatura.decorator.PacoteDecorator;
import com.stream.assinatura.model.Assinatura;
import com.stream.assinatura.model.AssinaturaBase;
import com.stream.assinatura.model.PacoteAdicional;

import java.util.Set;

public class GerenciadorAssinatura {
    public static Assinatura criarAssinatura(Set<PacoteAdicional> pacotes) {
        Assinatura assinatura = new AssinaturaBase();

        if (pacotes != null) {
            for (PacoteAdicional pacote : pacotes) {
                assinatura = new PacoteDecorator(assinatura, pacote);
            }
        }

        return assinatura;
    }
}