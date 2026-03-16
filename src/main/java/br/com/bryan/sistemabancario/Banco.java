
package br.com.bryan.sistemabancario;

import java.util.ArrayList;

public class Banco {
    private ArrayList <Conta> contas = new ArrayList<>();

    public ArrayList<Conta> getContas() {
        return contas;
    }

    private void setContas(ArrayList<Conta> contas) {
        this.contas = contas;
    }
    
    public void listaContas(){
        for(Conta c: contas){
            System.out.println(c.toString());
        }
    }
    
    public void adicionarConta(Conta conta){
        contas.add(conta);
    }
    
    public void transferencia(Conta contaOrigem, Conta contaDestino, double valor){
        if (contaOrigem.getSaldo() >= valor){
            contaOrigem.sacar(valor);
            contaDestino.depositar(valor);
            System.out.println("Transfência Concluída");
        } else{
            System.out.println("Transfência Inválida");
        }
    }
    
    public Conta encontrarConta(int numeroConta){
        for(Conta conta: contas){
            if(conta.getNumeroConta() == numeroConta){
                return conta;
            }
        }
        return null;
    }
}
