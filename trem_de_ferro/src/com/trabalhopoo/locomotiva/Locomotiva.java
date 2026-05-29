package com.trabalhopoo.locomotiva;

public class Locomotiva {
    private int velocidade;
    private int limiteDeVagoes;

    public Locomotiva(int limiteDeVagoes) {
        this.limiteDeVagoes = limiteDeVagoes;
        this.velocidade = 0;
    }

    public void acelerar(){
        this.velocidade += 10;
        System.out.println("Velocidade acelerada: " + this.velocidade);
    }

    public void frear(){
        if(this.velocidade >= 10) {
            this.velocidade -= 10;
            System.out.println("Velocidade freada: " + this.velocidade);
        } else {
            System.out.println("O trem está parado!");
        }
    }

    public void parar() {
        if(this.velocidade >= 0) {
            this.velocidade = 0;
            System.out.println("Parando o trem!");
        } else {
            System.out.println("O trem está parado!");
        }
    }

    public int getLimiteDeVagoes() {
        return limiteDeVagoes;
    }
}
