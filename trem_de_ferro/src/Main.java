import com.trabalhopoo.locomotiva.Locomotiva;
import com.trabalhopoo.locomotiva.Trem;
import com.trabalhopoo.vagoes.VagaoAnimais;
import com.trabalhopoo.vagoes.VagaoCarga;
import com.trabalhopoo.vagoes.VagaoPassageiro;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Informe o total de vagões da locomotiva: ");
        var totVagoes = input.nextInt();
        Locomotiva locomotiva = new Locomotiva(totVagoes);
        Trem trem = new Trem(locomotiva);

        System.out.println("Informe a capacidade do vagão de passageiros");
        var capacidadeDePassageiros = input.nextInt();
        VagaoPassageiro passageiros = new VagaoPassageiro(capacidadeDePassageiros);
        trem.adicionarVagao(passageiros);

        System.out.println("Informe a capacidade do vagão de animais");
        var capacidadedeAnimais = input.nextInt();
        VagaoAnimais animais = new VagaoAnimais(capacidadedeAnimais);
        trem.adicionarVagao(animais);

        System.out.println("Informe a capacidade do vagão de carga");
        var capacidadeDecarga = input.nextInt();
        VagaoCarga carga = new VagaoCarga(capacidadeDecarga);
        trem.adicionarVagao(carga);
        System.out.println();
        System.out.println();

        System.out.println("Quantidade de pessoas a bordo: ");
        var totalPassageiros = input.nextInt();
        passageiros.adicionar(totalPassageiros);

        System.out.println("Quantidade de animais a bordo: ");
        var totAnimais = input.nextInt();
        animais.adicionar(totAnimais);

        System.out.println("Quantidade de carga a bordo: ");
        var totCarga = input.nextInt();
        carga.adicionar(totCarga);
        System.out.println();


        trem.ListarVagoes();
        System.out.println();

        var comando = 0;
        while (comando != 3) {
            System.out.println("Sistema da locomotiva: ");
            System.out.println("""
                1 - acelerar
                2 - frear
                3 - finalizar sistema""");

            comando = input.nextInt();
            if (comando == 1) {
                locomotiva.acelerar();
            } else if (comando == 2) {
                locomotiva.frear();
            } else if (comando == 3) {
                System.out.println("Sistema finalizado!");
            } else {
                System.out.println("Comando Inválido!");
            }
        }
    }
}
