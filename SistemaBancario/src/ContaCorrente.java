package src;

public class ContaCorrente extends Conta implements Tributavel {

    private double atualSaque;
    private double atualTaxa;
    private double totalSaque;

    public ContaCorrente(String numeroConta, String agencia, double saldo, Cliente cliente) {
        super(numeroConta, agencia, saldo, cliente);
    }

    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }

    @Override
    public double getValor(double valor) {
        return valor * 0.01;
    }

    @Override
    public void sacar(double quantia) {
        double taxa = getValor(quantia);
        double total = quantia + taxa;

        if (quantia > 0 && total <= getSaldo()) {
            double novoSaldo = getSaldo() - total;
            setSaldo(novoSaldo);
            this.atualSaque = quantia;
            this.atualTaxa = taxa;
            this.totalSaque = total;

        } else {
            System.out.println("\n----------- SAQUE -----------");
            exibirInfo();
            System.out.printf(" Valor do saque: R$ %.2f\n", quantia);
            System.out.printf(" Valor da taxa: R$ %.2f\n", taxa);
            System.out.printf(" Total: R$ %.2f\n", total);
            System.out.println(" Saldo insuficiente para saque.");
            System.out.println("------------------------------");
        }
    }

    public void extratoSaque() {
        System.out.println("\n----------- SAQUE -----------");
        exibirInfo();
        System.out.printf(" Valor saque: R$ %.2f\n", atualSaque);
        System.out.printf(" Valor da taxa: R$ %.2f\n", atualTaxa);
        System.out.printf(" Total: R$ %.2f\n", totalSaque);
        System.out.printf(" Saldo anterior: R$ %.2f\n", getSaldo()+totalSaque);
        System.out.printf(" Saldo atual: R$ %.2f\n", getSaldo());
        System.out.println("------------------------------");
    }

    @Override
    public void depositar(double quantia) {
        super.depositar(quantia);
    }

    public void extratoDeposito() {
        super.extratoDeposito();
    }

    @Override
    public void transferir(Conta destino, double valor) {
        super.transferir(destino, valor);
    }


}
