package src;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nome;
    private String cpf;
    private List<Conta> contas;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.contas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }


    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public void exibirContas() {
        System.out.println("\n----------- CONTAS -----------\n");
        System.out.println(" Cliente: " + nome);
        System.out.println(" CPF: " + cpf + "\n");
        for (Conta conta : contas) {
            conta.exibirResumo();
        }
    }
}
