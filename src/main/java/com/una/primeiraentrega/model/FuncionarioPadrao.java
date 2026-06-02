package com.una.primeiraentrega.model;

public class FuncionarioPadrao extends Funcionario {

    public FuncionarioPadrao(String nome, String matricula) {
        super(nome, matricula);
    }

    public FuncionarioPadrao(String nome, String matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }

    @Override
    public double getSalarioFinal() {
        return salarioBase;
    }

    @Override
    public double getValorExtras() {
        return 0.0;
    }

    @Override
    public String getDescricaoExtras() {
        return "Extras: 0.0";
    }
}