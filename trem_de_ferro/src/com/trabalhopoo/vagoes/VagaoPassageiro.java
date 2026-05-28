package com.trabalhopoo.vagoes;

public class VagaoPassageiro extends Vagao {

    public VagaoPassageiro(int capacidade) {
        super(capacidade);
    }

    @Override
    public void adicionar(int quantidade) {
        if (ocupacao + quantidade <= capacidade) {
            ocupacao += quantidade;
            System.out.println("Passageiros adicionados!");
        } else {
            System.out.println("Limite do vagão utrapassado");
        }
    }

    @Override
    public String tipo() {
        return "Passageiro";
    }
}
