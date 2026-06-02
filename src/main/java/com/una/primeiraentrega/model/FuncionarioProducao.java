package com.una.primeiraentrega.model;

public class FuncionarioProducao extends Funcionario {
    private int quantidadeProduzida;
    private double valorPorPeca;

    public FuncionarioProducao(String nome, String matricula, int quantidadeProduzida, double valorPorPeca) {
        super(nome, matricula);
        this.quantidadeProduzida = quantidadeProduzida;
        this.valorPorPeca = valorPorPeca;
    }

    public FuncionarioProducao(String nome, String matricula, double salarioBase, int quantidadeProduzida, double valorPorPeca) {
        super(nome, matricula, salarioBase);
        this.quantidadeProduzida = quantidadeProduzida;
        this.valorPorPeca = valorPorPeca;
    }

    public int getQuantidadeProduzida() {
        return quantidadeProduzida;
    }

    public void setQuantidadeProduzida(int quantidadeProduzida) {
        this.quantidadeProduzida = quantidadeProduzida;
    }

    public double getValorPorPeca() {
        return valorPorPeca;
    }

    public void setValorPorPeca(double valorPorPeca) {
        this.valorPorPeca = valorPorPeca;
    }

    public double getBonusProdutividade() {
        return valorPorPeca * quantidadeProduzida;
    }

    @Override
    public double getSalarioFinal() {
        return salarioBase + getBonusProdutividade();
    }

    @Override
    public double getValorExtras() {
        return getBonusProdutividade();
    }

    @Override
    public String getDescricaoExtras() {
        return String.format("Produtividade: %.1f", getBonusProdutividade());
    }
}