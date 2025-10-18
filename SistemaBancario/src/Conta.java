package src;

public abstract class Conta {

    private double saldo;
    private String numeroConta;
    private String agencia;
    private Cliente cliente;
    private double saque;
    private double deposito;


    public Conta(String numeroConta, String agencia, double saldo, Cliente cliente) {
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = saldo;
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getTipoConta() {
        return "Conta";
    }

    public void sacar(double valor) {

        if (valor>0 && valor<=getSaldo()) {
            double novoSaldo = getSaldo() - valor;
            setSaldo(novoSaldo);
            this.saque = valor;
        } else {
            System.out.println("\n----------- SAQUE -----------");
            exibirInfo();
            System.out.printf(" Valor do saque: R$ %.2f\n", valor);
            System.out.println(" Saldo insuficiente para saque.");
            System.out.println("------------------------------");
        }
    }

    public void extratoSaque() {
        System.out.println("\n----------- SAQUE -----------");
        exibirInfo();
        System.out.printf(" Valor saque: R$ %.2f\n", saque);
        System.out.printf(" Saldo anterior: R$ %.2f\n", getSaldo()+saque);
        System.out.printf(" Saldo atual: R$ %.2f\n", getSaldo());
        System.out.println("------------------------------");
    }


    public void depositar(double valor) {

        this.deposito = valor;
        if(valor>0) {
            double novoSaldo = getSaldo() + valor;
            setSaldo(novoSaldo);
        } else {
            System.out.println("\n---------- DEPÓSITO ----------");
            exibirInfo();
            System.out.println(" Valor inválido para depósito.");
            System.out.println("------------------------------");
        }
    }

    public void extratoDeposito() {
        System.out.println("\n---------- DEPÓSITO ----------");
        exibirInfo();
        System.out.printf(" Valor depósito: R$ %.2f\n",deposito);
        System.out.printf(" Saldo anterior: R$ %.2f\n", getSaldo()-deposito);
        System.out.printf(" Saldo atual: R$ %.2f\n", getSaldo());
        System.out.println("------------------------------");
    }

    public void transferir(Conta destino, double valor) {

        System.out.println("\n-------- TRANSFERÊNCIA --------\n");
        System.out.println(" \n>REMETENTE:");
        exibirInfo();
        System.out.println(" \n>DESTINATÁRIO:");
        destino.exibirInfo();

        if(valor > 0 && valor <= getSaldo()) {
            double saldoAntes = getSaldo();
            this.sacar(valor);
            destino.depositar(valor);
            System.out.println(" \n>EXTRATO:");
            System.out.printf(" Valor transferido: R$ %.2f\n", valor);
            System.out.printf(" Saldo atual - Remetente: R$ %.2f\n", getSaldo());
            System.out.printf(" Saldo atual - Destinatário: R$ %.2f\n", destino.getSaldo());
            System.out.println("------------------------------");

        } else {
            System.out.println(" Transferência não realizada. Saldo insuficiente ou valor inválido.");
            System.out.println("------------------------------");
        }
    }



    public void exibirInfo() {
        System.out.println("\n          - CONTA -\n");
        System.out.println(" Cliente: " + cliente.getNome());
        System.out.println(" CPF: " + cliente.getCpf());
        System.out.println(" Ag " + agencia + " " + getTipoConta() + " " + getNumeroConta());
        System.out.printf(" Saldo: R$ %.2f\n", saldo);
        System.out.println("------------------------------");
    }


    public void exibirResumo(){
        System.out.println(" Ag " + agencia + " " + getTipoConta() + " " + getNumeroConta());
        System.out.printf(" Saldo: R$ %.2f\n", saldo);
    }



}
