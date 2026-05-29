package com.trabalhopoo.vagoes;

public abstract class Vagao {
    protected int capacidade;
    protected int ocupacao;

    public Vagao(int capacidade) {
        this.capacidade = capacidade;
        this.ocupacao = 0;
    }

    public abstract void adicionar(int quantidade);
    public abstract void remover(int quantidade);

    public abstract String tipo();

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public int getOcupacao() {
        return ocupacao;
    }

    public void setOcupacao(int ocupacao) {
        this.ocupacao = ocupacao;
    }
}
