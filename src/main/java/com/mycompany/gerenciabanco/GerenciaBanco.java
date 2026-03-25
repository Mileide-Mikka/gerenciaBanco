/* 
Relatório de Aula Prática - Linguagem Orientada a Objetos
Nome: Mileide Silva de Arruda - RA: 4998691103
Curso: Analise e Desenvolvimento de Sistemas - Terceiro Semestre
Professor: Anderson Emidio de Macedo Goncalves
*/
package com.mycompany.gerenciabanco;

import java.util.Scanner;

public class GerenciaBanco {

    public static void main(String[] args) {
        // Lê o que o usuário digita
        Scanner leitor = new Scanner(System.in);
        
        // Variáveis para os dados pessoais
        String nome;
        String sobrenome;
        String cpf;
        double saldo = 0.0; // Começa com saldo zero
        
        // 1. Coleta de dados iniciais
        System.out.println("SISTEMA BANCÁRIO - CADASTRO");
        System.out.print("Digite seu nome: ");
        nome = leitor.nextLine();
        
        System.out.print("Digite seu sobrenome: ");
        sobrenome = leitor.nextLine();
        
        System.out.print("Digite seu CPF: ");
        cpf = leitor.nextLine();
        
        // Variável para a escolha do menu
        int escolha = 0;
        
        // 2. Loop do Menu usando do...while 
        do {
            System.out.println("\nOlá, " + nome + " " + sobrenome + "!");
            System.out.println("Escolha uma operação:");
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Realizar Depósito");
            System.out.println("3 - Realizar Saque");
            System.out.println("4 - Encerrar");
            System.out.print("Opção: ");
            
            escolha = leitor.nextInt();
            
            // 3. Estrutura de decisão switch...case
            switch (escolha) {
                case 1:
                    System.out.println("Seu saldo atual é: R$ " + saldo);
                    break;
                    
                case 2:
                    System.out.print("Quanto deseja depositar? ");
                    double valorDeposito = leitor.nextDouble();
                    saldo = saldo + valorDeposito;
                    System.out.println("Depósito realizado!");
                    break;
                    
                case 3:
                    System.out.print("Quanto deseja sacar? ");
                    double valorSaque = leitor.nextDouble();
                    if (valorSaque <= saldo) {
                        saldo = saldo - valorSaque;
                        System.out.println("Saque realizado com sucesso!");
                    } else {
                        System.out.println("Erro: Saldo insuficiente!");
                    }
                    break;
                    
                case 4:
                    // Mensagem de despedida
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                    
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
            
        } while (escolha != 4); // Repete até o usuário digitar 4

        leitor.close();
    }
}
