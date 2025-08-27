import java.util.Scanner;
public class Questao2 {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Digite sua nota do primeiro bimestre: ");
    double nota1 = input.nextDouble();

    System.out.println("Digite sua nota do segundo bimestre: ");
    double nota2 = input.nextDouble();

    System.out.println("Digite sua nota do terceiro bimestre: ");
    double nota3 = input.nextDouble();

    System.out.println("Digite sua nota do quarto bimestre: ");
    double nota4 = input.nextDouble();

    double notaf = (nota1 + nota2 + nota3 + nota4) / 4;

    if (notaf >= 7 ){
        System.out.printf("Aprovado! sua nota final foi: " + notaf);
    } else if (notaf >= 5 & notaf < 7){
        System.out.printf("Recuperação! sua nota final foi: " + notaf);
    } else if (notaf < 5){
        System.out.printf("Reprovado! sua nota final foi: " + notaf);
    }
    }
}