package src;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String numeroConta, String agencia, double saldo, Cliente cliente) {
        super(numeroConta, agencia, saldo, cliente);
    }

    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }

    @Override
    public void sacar(double quantia) {
        super.sacar(quantia);
    }

    @Override
    public void extratoSaque() {
        super.extratoSaque();
    }

    @Override
    public void depositar(double quantia) {
        super.depositar(quantia);
    }

    @Override
    public void extratoDeposito() {
        super.extratoDeposito();
    }
    @Override
    public void transferir(Conta destino, double valor) {
        super.transferir(destino, valor);
    }

}
