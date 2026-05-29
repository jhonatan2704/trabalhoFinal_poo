package com.trabalhopoo.vagoes;

public class VagaoAnimais extends Vagao {

    public VagaoAnimais(int capacidade) {
        super(capacidade);
    }

    @Override
    public void adicionar(int quantidade) {
        if (ocupacao + quantidade <= capacidade) {
            ocupacao += quantidade;
            System.out.println("Animais adicionados!");
        } else {
            System.out.println("Limite do vagão utrapassado");
        }
    }

    @Override
    public void remover(int quantidade) {
        if (ocupacao - quantidade >= 0 && ocupacao - quantidade <= capacidade) {
            ocupacao -= quantidade;
            System.out.println("Animais retirados!");
        } else {
            System.out.println("Limite de retirada do vagão inválida");
        }
    }

    @Override
    public String tipo() {
        return "Animal";
    }
}
