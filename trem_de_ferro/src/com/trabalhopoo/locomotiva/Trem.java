package com.trabalhopoo.locomotiva;

import com.trabalhopoo.vagoes.Vagao;

import java.util.ArrayList;
import java.util.List;

public class Trem {
    private Locomotiva locomotiva;
    private List<Vagao> vagaos;

    public Trem(Locomotiva locomotiva) {
        this.locomotiva = locomotiva;
        this.vagaos = new ArrayList<>();
    }

    public void adicionarVagao(Vagao vagao) {
        if (vagaos.size() < locomotiva.getLimiteDeVagoes()) {
            vagaos.add(vagao);
            System.out.println("Vagão adicionado!");
        } else {
            System.out.println("Limite atingido.");
        }
    }

    public void ListarVagoes() {
        System.out.println("=== Vagões === ");
        for (Vagao vagao : vagaos) {
            System.out.println(vagao.tipo());
        }
    }

    public void buscaDeVagao(String tipo) {
        for (Vagao vagao : vagaos) {
            if (vagao.tipo().equalsIgnoreCase(tipo)) {
                System.out.println("Capacidade: " + vagao.getCapacidade() + " - Ocupação: " + vagao.getOcupacao());
                break;
            }
        }
    }
}
