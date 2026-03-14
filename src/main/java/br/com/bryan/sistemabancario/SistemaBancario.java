
package br.com.bryan.sistemabancario;

import java.util.Scanner;

public class SistemaBancario {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        
        int opcao, numeroConta;
        
        double valor;
        
        Banco banco = new Banco();
        do{
            System.out.println("========== MENU ==========");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir");
            System.out.println("5 - Listrar contas");
            System.out.println("0 - Sair");
            System.out.print("Informar opção: ");
            opcao = ler.nextInt();
            
            ler.nextLine();
            
            System.out.println("==========================");
            switch(opcao){
                case 0:
                    System.out.println("Menu Encerrado");
                    break;
                case 1:
                    System.out.print("Nome Completo: ");
                    String nome = ler.nextLine();

                    System.out.print("CPF: ");
                    String cpf = ler.nextLine();

                    Cliente cliente = new Cliente(nome, cpf);

                    Conta conta = new Conta(cliente);

                    System.out.printf("\n=======================\n");
                    System.out.println(conta.toString());
                    System.out.println("=======================");

                    banco.adicionarConta(conta);
                    break;
                case 2:
                    System.out.print("Número da conta: ");
                    numeroConta = ler.nextInt();
                    ler.nextLine();
                    
                    Conta contaEncontrada = banco.encontrarConta(numeroConta);
                    
                    if(contaEncontrada == null){
                        System.out.println("Conta não encontrada");
                    } else{
                        System.out.print("Valor do deposito: R$ ");
                        valor = ler.nextDouble();
                        ler.nextLine();
                        
                        contaEncontrada.depositar(valor);
                    }
                        break;

                case 3:
                    System.out.print("Número da conta: ");
                    numeroConta = ler.nextInt();
                    ler.nextLine();
                    
                    contaEncontrada = banco.encontrarConta(numeroConta);
                    
                    if(contaEncontrada != null){
                        System.out.print("Valor do saque: R$ ");
                        valor = ler.nextDouble();
                        ler.nextLine();
                        
                        contaEncontrada.sacar(valor);
                    } else{
                        System.out.println("Conta não encontrada");
                    }
                    break;
                case 4:
                    System.out.println("========== TRANSFÊNCIA ==========");
                    
                    System.out.print("Número da conta de origem: ");
                    int numeroOrigem = ler.nextInt();
                    ler.nextLine();
                    
                    System.out.print("Número da conta de destino: ");
                    int numeroDestino = ler.nextInt();
                    ler.nextLine();
                    
                    Conta contaOrigem = banco.encontrarConta(numeroOrigem);
                    
                    Conta contaDestino = banco.encontrarConta(numeroDestino);

                    if(contaOrigem != null && contaDestino != null){
                        if(contaOrigem != null){
                            if(contaDestino != null){
                                System.out.print("Valor de transfência: R$ ");
                                valor = ler.nextDouble();
                                ler.nextLine();

                                banco.transferencia(contaOrigem, contaDestino, valor);
                            } else{
                                System.out.println("Conta de destino não encontrada");
                            }
                        } else{
                            System.out.println("Conta de origem não encontrada");
                        }
                    } else{
                        System.out.println("contas não encontradas");
                    }
                    
                    System.out.println("=================================");
                    break;
                case 5:
                    banco.listaContas();
                    break;
                default:
                    System.out.println("Opção Inválida");
            }
        }while(opcao != 0);
        ler.close();
    }
}
