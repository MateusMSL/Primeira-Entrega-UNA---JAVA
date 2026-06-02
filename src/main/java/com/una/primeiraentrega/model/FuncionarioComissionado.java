package com.una.primeiraentrega.model;

public class FuncionarioComissionado extends Funcionario {
    private double totalVendas;
    private double percentualComissao;

    public FuncionarioComissionado(String nome, String matricula, double totalVendas, double percentualComissao) {
        super(nome, matricula);
        this.totalVendas = totalVendas;
        this.percentualComissao = percentualComissao;
    }

    public FuncionarioComissionado(String nome, String matricula, double salarioBase, double totalVendas, double percentualComissao) {
        super(nome, matricula, salarioBase);
        this.totalVendas = totalVendas;
        this.percentualComissao = percentualComissao;
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(double totalVendas) {
        this.totalVendas = totalVendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }

    public double getComissao() {
        return totalVendas * percentualComissao / 100.0;
    }

    @Override
    public double getSalarioFinal() {
        return salarioBase + getComissao();
    }

    @Override
    public double getValorExtras() {
        return getComissao();
    }

    @Override
    public String getDescricaoExtras() {
        return String.format("Comissão: %.1f", getComissao());
    }
}