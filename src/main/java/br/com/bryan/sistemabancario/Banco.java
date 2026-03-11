
package br.com.bryan.sistemabancario;

import java.util.ArrayList;

public class Banco {
    private ArrayList <Conta> contas = new ArrayList<>();

    public ArrayList<Conta> getContas() {
        return contas;
    }

    public void setContas(ArrayList<Conta> contas) {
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
}
