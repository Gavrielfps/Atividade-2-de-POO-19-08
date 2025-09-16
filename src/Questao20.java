import java.util.Scanner;
public class Questao20 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o valor da compra em reais: ");
        double valor = input.nextDouble();

        if(valor <= 100){
            System.out.println("Sua compra não atendeu aos requisitos para receber o desconto.");
        } else if(valor > 100.01 && valor <= 500){
            double desconto10 = valor * 0.10;
            double valorfinal10 =  valor - desconto10;
            System.out.println("Sua compra atendeu aos requisitos para receber o desconto que foi de 10% e o valor final foi de: " + valorfinal10);
        } else if(valor > 500){
            double desconto20 = valor * 0.20;
            double valorfinal20 =  valor - desconto20;
            System.out.println("Sua compra atendeu aos requisitos para receber o desconto que foi de 20% e o valor final foi de: " + valorfinal20);
        }
    }
}