package academy.devdojo.maratonajava.introducao;
// && (and)  || (or)   ! (negaçao)
public class Aula4OperadoresLogicos {
    public static void main (String [] args){
        int idade = 35;
        float salario = 3500f;
        boolean isDentroDaleiMaiorQueTrinta = idade >= 30 && salario >= 4612;
        boolean isDentroDaleiMenorQueTrinta = idade >= 30 && salario >= 3381;
        System.out.println("isDentroDaleiMaiorQueTrinta "+isDentroDaleiMaiorQueTrinta);
        System.out.println("isDentroDaleiMenorQueTrinta "+isDentroDaleiMenorQueTrinta);
    }
}
