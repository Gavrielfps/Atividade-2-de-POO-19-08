import java.util.Scanner;
public class Questao10 {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Digite qual é o turno que você estuda (M - Matutino / V - Vespertino / N - Noturno): ");
    String turno = input.nextLine();

    if (turno.equals("M")){
        System.out.println("Bom dia!");
    } else if (turno.equals("V")){
        System.out.println("Boa Tarde!");
    } else if (turno.equals("N")){
        System.out.println("Boa Noite!");
    } else {
        System.out.println("Valor Inválido!");
    }
    }
}