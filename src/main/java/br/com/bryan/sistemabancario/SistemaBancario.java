
package br.com.bryan.sistemabancario;

import java.util.Scanner;

public class SistemaBancario {

    public static void main(String[] args) {
        /*Scanner ler = new Scanner(System.in);
        int opcao;
        Cliente c = new Cliente("Bryan", "000.000.000.00");
        
        Conta brasil = new Conta(3546, 0f, c);
        
        Conta caixa = new Conta(3546, 564.00f, c);
        
        Banco b = new Banco();
        
        b.adicionarConta(caixa);
        b.adicionarConta(brasil);
        
        b.listaContas();*/
        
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
            System.out.println("==========================");
            switch(opcao){
                case 0:
                    
                    break;
                case 1:
                    
                    break;
                case 2:
                    
                    break;
                case 3:
                    
                    break;
                case 4:
                    
                    break;
                case 5:
                    
                    break;
                default:
                    System.out.println("Opção Inválida");
            }
        }while(opcao != 0);
    }
}
