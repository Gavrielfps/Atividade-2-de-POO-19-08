import java.util.Scanner;
public class Questao12 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int num = input.nextInt();

        if(num <= 1) {
            System.out.println("Não é primo!");
        } else {
            boolean primo = true;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    primo = false;
                    break;
                }
            }
            if (primo == true) {
                System.out.println("É primo!");
            } else {
                System.out.println("Não é primo");
            }
        }
    }
}