import java.util.Scanner;
public class Questao3 {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.println("Digite um número: ");
    int num = input.nextInt();

    if( num >= 1 ){
        System.out.println("Seu número é Positivo!");
    } else if ( num < 0 ) {
        System.out.println("Seu número é negativo!");
    }

   if ( num % 2 == 0 ){
       System.out.println("Esse número é par!");
   } else {
       System.out.println("Esse número é ímpar!");
   }

   if ( num == 0 ) {
       System.out.println("Seu número é zero!");
   }
    }
}