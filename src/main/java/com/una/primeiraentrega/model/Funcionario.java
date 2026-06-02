package com.una.primeiraentrega.model;

public abstract class Funcionario {
    protected String nome;
    protected String matricula;
    protected double salarioBase;

    public static final double SALARIO_BASE_PADRAO = 1500.0;

    public Funcionario(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = SALARIO_BASE_PADRAO;
    }

    public Funcionario(String nome, String matricula, double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract double getSalarioFinal();

    public abstract double getValorExtras();

    public abstract String getDescricaoExtras();
}