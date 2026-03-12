
package br.com.bryan.sistemabancario;

import java.util.Random;

public class Conta {
    private int numeroConta;
    private double saldo;
    private Cliente titular;

    public Conta(Cliente titular) {
        Random gerador = new Random();
        numeroConta = gerador.nextInt(10000);
        this.saldo = 0;
        this.titular = titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {
        this.titular = titular;
    }
    
    public void sacar(double valor){
        if(valor > 0){
            if(this.getSaldo() >= valor){
                this.setSaldo(this.saldo - valor);
            } else {
                System.out.println("Saldo Insuficiente");
            }
        } else{
            System.out.println("Valor Inválido");
        }
    }
    
    public void depositar(double valor){
        if(valor > 0){
            this.setSaldo(this.saldo + valor);
        } else{
            System.out.println("Saldo Insuficiente");
        }
    }

    @Override
    public String toString() {
        return "Conta{" + "numeroConta=" + numeroConta + ", saldo=" + saldo + ", titular=" + titular.getNome() + '}';
    }
    
    
}
