package academy.devdojo.maratonajava.introducao;
/*
Operadores : + - / *
 */
public class Aula04Operadores {
    public static void main (String[] args){
        int numero01= 10;
        int numero02= 20;
        int resultadoFinal=numero01+numero02;
        System.out.println(resultadoFinal);

        //%
        int resto = 21 % 7;
        System.out.println(resto);


        //<(menor)  (maior)>  <=  >=  ==(comparando) (diferente) !=

        boolean isDezMaiorqueVinte = 10 > 20;
        boolean isDezMenorqueVinte = 10 < 20;
        boolean isDezIgualaVinte = 10 == 20;
        boolean isDezigualaDez = 10 == 10;
        boolean isDezDiferenteDez = 10 != 10;
        System.out.println("isDezMaiorqueVinte "+isDezMaiorqueVinte);
        System.out.println("isDezMaiorqueVinte "+isDezMenorqueVinte);
        System.out.println("isDezigualaVinte " +isDezIgualaVinte);
        System.out.println("isDezIgualaDez " +isDezigualaDez);
        System.out.println("IsDezDiferenteDez " + isDezDiferenteDez);

        // && (AND) , || (OR), !(negação)
    }
}
