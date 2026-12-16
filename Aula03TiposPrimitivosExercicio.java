package academy.devdojo.maratonajava.introducao;

import java.time.LocalDateTime;

/*
Pratica:
Crie variaveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem:
Eu <nome>, morando no endereço <endereço>,
confirmo que recebi o salario de <salario>, na data <data>
 */
public class Aula03TiposPrimitivosExercicio {
    public static void main (String[] args){
        String nome = "Rodrigo";
        String endereco = " Santa Terezinha II";
        double salario = 2000.0;
        String dataRecebimentoSalario= "13/12/2026";

        System.out.println("Eu "+nome+ " morando no endereço "+endereco+ " Confirmo que recebi o salario de "+salario+" na data " +dataRecebimentoSalario);
    }
}
