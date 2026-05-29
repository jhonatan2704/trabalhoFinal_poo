package com.trabalhopoo.vagoes;

public class VagaoCarga extends Vagao {
    public VagaoCarga(int capacidade) {
        super(capacidade);
    }

    @Override
    public void adicionar(int quantidade) {
        if (ocupacao + quantidade <= capacidade) {
            ocupacao += quantidade;
            System.out.println("Carga adicionada!");
        } else {
            System.out.println("Limite do vagão utrapassado");
        }
    }

    @Override
    public void remover(int quantidade) {
        if (ocupacao - quantidade >= 0 && ocupacao - quantidade <= capacidade) {
            ocupacao -= quantidade;
            System.out.println("Carga retirada!");
        } else {
            System.out.println("Limite de retirada do vagão inválida");
        }
    }

    @Override
    public String tipo() {
        return "Carga";
    }
}
