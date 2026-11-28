package test;

import dominio.ContaBancaria;

public class ContaBancariaTest {
    public static void main(String[] args) {

        ContaBancaria contaBancaria01 = new ContaBancaria();
        ContaBancaria contaBancaria02 = new ContaBancaria();

        //criacao das contas
        contaBancaria01.setTitular("Bigode");
        contaBancaria01.setNumeroConta(123);

        // depositar e sacar 01
        contaBancaria02.setTitular("Lucas");
        contaBancaria02.setNumeroConta(456);

        // depositar e sacar 02
        contaBancaria01.depositar(1000);
        contaBancaria01.sacar(350);

        // Exibindo os dados
        System.out.println("=== CONTA 01 ===");
        contaBancaria01.exibirDados();

        System.out.println("=== CONTA 02 ===");
        contaBancaria02.exibirDados();

        // Passo 8 - Testando validações
        System.out.println("=== TESTANDO VALIDACOES ===");

        contaBancaria01.depositar(-100);

        contaBancaria01.sacar(5000);

        contaBancaria02.depositar(0);

        contaBancaria02.sacar(-50);

        // Passo 9 - Exibindo os dados
        System.out.println("\n========== CONTA 01 ==========");
        contaBancaria01.exibirDados();

        System.out.println("========== CONTA 02 ==========");
        contaBancaria02.exibirDados();


    }
}
