package br.senai.sp.jandira.ds1t.comissoes.model;

import java.util.Scanner;

public class Vendedor {

    String nomeVendedor;
    double totalVendas;
    double percentualComissao;
    double valorComissao;

    public void receberDados() {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Ola! Por favor, escreva o nome do vendedor:");
        nomeVendedor = leitor.nextLine();

        System.out.print("Ótimo! Agora digite o total de vendas realizadas em R$:");
        totalVendas = leitor.nextDouble();

        calcularComissao();

    }

    public void calcularComissao() {
        if (totalVendas < 20000) {
            percentualComissao = 5;
        } else {
            percentualComissao = 10;
        }

        valorComissao = (percentualComissao / 100) * totalVendas;

        exibirResultados();
    }

    public void exibirResultados(){
        String valorComissaoComDuasCasasDecimais = String.format("%.2f", valorComissao);
        String totalVendasComDuasCasasDecimais = String.format("%.2f", totalVendas);
        String percentualComissaoSemDecimal = String.format("%.0f", percentualComissao);

        System.out.println("----------------------------------");
        System.out.println("Vendedor: " + nomeVendedor);
        System.out.println("Total de vendas: R$" + totalVendasComDuasCasasDecimais);
        System.out.println("Percentual de comissão: " + percentualComissaoSemDecimal + "%");
        System.out.println("Valor da comissão: R$" + valorComissaoComDuasCasasDecimais);
        System.out.println("----------------------------------");
    }

}
