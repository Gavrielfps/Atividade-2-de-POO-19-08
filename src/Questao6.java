import java.util.Scanner;
public class Questao6 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite a sua idade: ");
        int idade = input.nextInt();

        if ( idade >= 0 & idade <= 12 ){
            System.out.println("0 a 12: Criança!");
        } else if ( idade >= 13 & idade <= 17) {
            System.out.println("13 a 17: Adolescente!");
        } else if ( idade >= 18 & idade <= 59) {
            System.out.println("18 a 59: Adulto!");
        } else if ( idade >= 60) {
            System.out.println("60 ou mais: Idoso!");
        }
    }
}