package Conta;

public class ContaCorrente extends Conta {

    public ContaCorrente(String titular, double saldoInicial){
        super(titular, saldoInicial);
    }

    @Override
    public void sacar(double valor){
        if(getSaldo() >= valor){
            setSaldo(getSaldo() - valor);
        }else {
            System.out.println("Saldo insuficiente!");
        }
    }
}
