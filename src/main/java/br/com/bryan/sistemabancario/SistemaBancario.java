
package br.com.bryan.sistemabancario;

public class SistemaBancario {

    public static void main(String[] args) {
        Cliente c = new Cliente("Bryan", "000.000.000.00");
        
        Conta brasil = new Conta(3546, 0f, c);
        
        Conta caixa = new Conta(3546, 564.00f, c);
        
        Banco b = new Banco();
        
        b.adicionarConta(caixa);
        b.adicionarConta(brasil);
        
        b.listaContas();
    }
}
