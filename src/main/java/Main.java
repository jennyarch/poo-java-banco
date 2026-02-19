import Conta.Conta;
import Conta.ContaCorrente;
import Conta.ContaPoupanca;

public class Main {
    public static void main(String[] args) {

        Conta conta1 = new ContaCorrente("Maria", 1000);
        Conta conta2 = new ContaPoupanca("João", 500);

        conta1.depositar(500);
        conta1.sacar(300);

        conta2.sacar(600);

        System.out.println("Saldo atual Maria: " + conta1.getSaldo());
        System.out.println("Saldo atual João: " + conta2.getSaldo());

    }
}
