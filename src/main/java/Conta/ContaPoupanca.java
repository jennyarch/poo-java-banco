package Conta;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String titular, double saldoInicial){
        super(titular, saldoInicial);
    }

    @Override
    public void sacar(double valor){
        if(getSaldo() >= valor){
            setSaldo(getSaldo() - valor);
        }else {
            System.out.println("Saldo insuficiente na poupança!");
        }
    }
}
