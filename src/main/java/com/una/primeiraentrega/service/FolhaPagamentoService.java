package com.una.primeiraentrega.service;

import com.una.primeiraentrega.model.*;

import java.util.ArrayList;
import java.util.Scanner;

public class FolhaPagamentoService {
    private ArrayList<Funcionario> funcionarios;
    private Scanner scanner;

    public FolhaPagamentoService() {
        this.funcionarios = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void cadastrarFuncionarioPadrao() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        FuncionarioPadrao funcionario = new FuncionarioPadrao(nome, matricula);
        funcionarios.add(funcionario);
        System.out.println("Funcionário padrão cadastrado com sucesso!\n");
    }

    public void cadastrarFuncionarioComissionado() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Informe valor das vendas: ");
        double totalVendas = scanner.nextDouble();
        System.out.print("Informe comissão percentual: ");
        double percentualComissao = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        FuncionarioComissionado funcionario = new FuncionarioComissionado(nome, matricula, totalVendas, percentualComissao);
        funcionarios.add(funcionario);
        System.out.println("Funcionário comissionado cadastrado com sucesso!\n");
    }

    public void cadastrarFuncionarioProducao() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Informe qtde de peças: ");
        int quantidadeProduzida = scanner.nextInt();
        System.out.print("Informe valor da peça: ");
        double valorPorPeca = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        FuncionarioProducao funcionario = new FuncionarioProducao(nome, matricula, quantidadeProduzida, valorPorPeca);
        funcionarios.add(funcionario);
        System.out.println("Funcionário de produção cadastrado com sucesso!\n");
    }

    public void gerarFolhaPagamento() {
        System.out.println("\n=== FOLHA DE PAGAMENTO ===");
        System.out.println("Total de pessoas cadastradas: " + funcionarios.size());

        for (Funcionario func : funcionarios) {
            System.out.println("\nNome: " + func.getNome());
            System.out.println("Matrícula: " + func.getMatricula());
            System.out.println("Salário Fixo: " + func.getSalarioBase());
            System.out.println(func.getDescricaoExtras());
            System.out.println("Salário final: " + func.getSalarioFinal());
        }
        System.out.println();
    }

    public int lerOpcaoMenu() {
        if (scanner.hasNextInt()) {
            int opcao = scanner.nextInt();
            scanner.nextLine(); // consume newline
            return opcao;
        } else {
            scanner.nextLine(); // consume invalid input
            return -1;
        }
    }

    public void fecharScanner() {
        scanner.close();
    }

    public int getTotalFuncionarios() {
        return funcionarios.size();
    }
}
