import java.util.Scanner;
public class Questao15 {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Digite o ano: ");
    int ano = input.nextInt();

    if(ano % 4 == 0 &&  ano % 100 != 0 ||  ano % 400 == 0) {
        System.out.println("Seu ano é Bissexto!");
    } else {
        System.out.println("Não é Bissexto!");
    }
    }
}