import java.util.Scanner;
public class Questao17 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        int numero1 = input.nextInt();
        System.out.print("Digite o segundo numero: ");
        int numero2 = input.nextInt();
        System.out.print("Digite o terceiro numero: ");
        int numero3 = input.nextInt();

        if(numero1 <= numero2 && numero1 <= numero3){
            System.out.println(numero1);

            if(numero2 <= numero3){
                System.out.println(numero2);
                System.out.println(numero3);
            } else {
                System.out.println(numero3);
                System.out.println(numero2);
            }

        } else if(numero2 <= numero1 && numero2 <= numero3){
            System.out.println(numero2);

            if(numero1 <= numero3){
                System.out.println(numero1);
                System.out.println(numero3);
            } else {
                System.out.println(numero3);
                System.out.println(numero1);
            }
        } else {
            System.out.println(numero3);

            if(numero1 <= numero2){
                System.out.println(numero1);
                System.out.println(numero2);
            } else {
                System.out.println(numero2);
                System.out.println(numero1);
            }
        }
    }
}