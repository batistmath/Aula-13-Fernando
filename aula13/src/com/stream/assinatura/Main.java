package com.stream.assinatura;

import com.stream.assinatura.model.Assinatura;
import com.stream.assinatura.model.PacoteAdicional;
import com.stream.assinatura.service.GerenciadorAssinatura;

import java.util.EnumSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<PacoteAdicional> pacotesEscolhidos = EnumSet.noneOf(PacoteAdicional.class);
        int opcao = -1;

        System.out.println("Bem-vindo ao Servico de Stream!");
        System.out.println("A Assinatura Base (R$ 9,99) ja esta inclusa no seu plano inicial.");

        while (opcao != 0) {
            System.out.println("\nSelecione um pacote adicional ou 0 para finalizar:");
            System.out.println("1 - " + PacoteAdicional.MULTI_DISPOSITIVO.getNome() + " (R$ " + PacoteAdicional.MULTI_DISPOSITIVO.getValor() + ")");
            System.out.println("2 - " + PacoteAdicional.FRETE_GRATIS.getNome() + " (R$ " + PacoteAdicional.FRETE_GRATIS.getValor() + ")");
            System.out.println("3 - " + PacoteAdicional.CAIXA_SURPRESA.getNome() + " (R$ " + PacoteAdicional.CAIXA_SURPRESA.getValor() + ")");
            System.out.println("4 - " + PacoteAdicional.CARTAO_PLATINUM.getNome() + " (R$ " + PacoteAdicional.CARTAO_PLATINUM.getValor() + ")");
            System.out.println("5 - " + PacoteAdicional.CASH_BACK.getNome() + " (R$ " + PacoteAdicional.CASH_BACK.getValor() + ")");
            System.out.println("0 - Finalizar e fechar pedido");
            System.out.print("Sua opcao: ");

            opcao = scanner.nextInt();
            PacoteAdicional pacoteSelecionado = null;

            switch (opcao) {
                case 1: 
                    pacoteSelecionado = PacoteAdicional.MULTI_DISPOSITIVO; 
                    break;
                case 2: 
                    pacoteSelecionado = PacoteAdicional.FRETE_GRATIS; 
                    break;
                case 3: 
                    pacoteSelecionado = PacoteAdicional.CAIXA_SURPRESA; 
                    break;
                case 4: 
                    pacoteSelecionado = PacoteAdicional.CARTAO_PLATINUM; 
                    break;
                case 5: 
                    pacoteSelecionado = PacoteAdicional.CASH_BACK; 
                    break;
                case 0: 
                    break;
                default: 
                    System.out.println("Opcao invalida. Tente novamente."); 
                    continue;
            }

            if (pacoteSelecionado != null) {
                if (pacotesEscolhidos.contains(pacoteSelecionado)) {
                    System.out.println("-> ATENCAO: Este pacote ja foi adicionado na sua assinatura!");
                } else {
                    pacotesEscolhidos.add(pacoteSelecionado);
                    System.out.println("-> Pacote adicionado com sucesso!");
                }
            }
        }

        Assinatura assinaturaFinal = GerenciadorAssinatura.criarAssinatura(pacotesEscolhidos);
        imprimirRecibo(assinaturaFinal);
        
        scanner.close();
    }

    private static void imprimirRecibo(Assinatura assinatura) {
        System.out.println("\n========================================");
        System.out.println("RESUMO DA SUA ASSINATURA FINAL");
        System.out.println("========================================");
        System.out.println("ITENS ADQUIRIDOS:");
        System.out.println(assinatura.getDescricao());
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL A PAGAR: R$ %.2f\n", assinatura.getPreco());
        System.out.println("========================================\n");
    }
}