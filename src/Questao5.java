import java.util.Scanner;
public class Questao5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número de 1 a 7 que representa os dias da semana (1 = Domingo, 2 = Segunda, ..., 7 = Sábado): ");
        int num1 = input.nextInt();

        if (num1 == 1) {
            System.out.println("1 - Domingo");
        } else if (num1 == 2) {
            System.out.println("2 - Segunda-Feira");
        } else if (num1 == 3) {
            System.out.println("3 - Terça-Feira");
        } else if (num1 == 4) {
            System.out.println("4 - Quarta-Feira");
        } else if (num1 == 5) {
            System.out.println("5 - Quinta-Feira");
        } else if (num1 == 6) {
            System.out.println("6 - Sexta-Feira");
        } else if (num1 == 7) {
            System.out.println("7 - Sábado");
        } else {
            System.out.println("Dia inválido!");
        }
    }
}