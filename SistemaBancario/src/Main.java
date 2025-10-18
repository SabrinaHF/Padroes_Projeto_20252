package src;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        Cliente c1 = new Cliente("Hulk Bárbaro", "123.456.789-00");
        Cliente c2 = new Cliente("Bolinha Holanda", "987.654.321-00");
        Cliente c3 = new Cliente("Millôr Fernandes", "054.987.123-00");

        Conta conta1 = new ContaCorrente("12345-6", "0123", 11000.00, c1);
        Conta conta2 = new ContaPoupanca("54321-0", "0123", 6000.85, c1);
        Conta conta3 = new ContaCorrente("98765-0", "0456", 15.13, c2);
        Conta conta4 = new ContaPoupanca("21212-2", "0456", 7466.24, c2);
        Conta conta5 = new ContaPoupanca("89754-8", "0251", 580.50, c3);

        c1.adicionarConta(conta1);
        c1.adicionarConta(conta2);
        c2.adicionarConta(conta3);
        c2.adicionarConta(conta4);
        c3.adicionarConta(conta5);

        c1.exibirContas();
        c2.exibirContas();
        c3.exibirContas();

        conta1.sacar(550);
        conta1.extratoSaque();

        conta5.sacar(80);
        conta5.extratoSaque();

        conta3.depositar(5290);
        conta3.extratoDeposito();

        conta4.transferir(conta5,6500);
    }
}
