import java.util.Scanner;
public class Questao8 {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Digite um número: ");
    int num = input.nextInt();

    System.out.println("Agora digite um número que marque um inicio de um intervalo: ");
    int numini = input.nextInt();

    System.out.println("Agora digite um número que marque um fim de um intervalo: ");
    int numfim = input.nextInt();

    if (numini < num && numfim > num) {
        System.out.println("Dentro do intervalo");
    } else {
        System.out.println("Fora do intervalo");
    }
    }
}