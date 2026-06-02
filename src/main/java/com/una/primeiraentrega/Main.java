package com.una.primeiraentrega;

import com.una.primeiraentrega.service.FolhaPagamentoService;

public class Main {
    public static void main(String[] args) {
        FolhaPagamentoService service = new FolhaPagamentoService();
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            opcao = service.lerOpcaoMenu();

            switch (opcao) {
                case 1:
                    service.cadastrarFuncionarioPadrao();
                    break;
                case 2:
                    service.cadastrarFuncionarioComissionado();
                    break;
                case 3:
                    service.cadastrarFuncionarioProducao();
                    break;
                case 4:
                    service.gerarFolhaPagamento();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.\n");
                    break;
            }
        }

        service.fecharScanner();
    }

    private static void exibirMenu() {
        System.out.println("=== SISTEMA DE FOLHA DE PAGAMENTO ===");
        System.out.println("1 - Cadastrar Funcionário Padrão");
        System.out.println("2 - Cadastrar Funcionário Comissionado");
        System.out.println("3 - Cadastrar Funcionário Produção");
        System.out.println("4 - Gerar Folha de Pagamento");
        System.out.println("0 - Sair do Programa");
        System.out.print("Escolha uma opção: ");
    }
}