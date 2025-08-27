import java.util.Scanner;
public class Questao4 {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Digite seu primeiro número: ");
    double num1 = input.nextDouble();

    System.out.print("Digite o seu segundo número: ");
    double num2 = input.nextDouble();

    System.out.print("Digite a operação que deseja realizar (+, -, *, /): ");
    String op = input.next();

    if (op.equals("/")){
        if (num1 == 0 || num2 == 0){
            System.out.println("Erro: divisão por zero");
        }
    }

    if (op.equals("+")){
        double soma = (num1 + num2);
        System.out.printf("Resultado: " + soma);
    } else if (op.equals("-")){
        double subtracao = (num1 - num2);
        System.out.printf("Resultado: " + subtracao);
    } else if (op.equals("*")){
        double multiplicacao = (num1 * num2);
        System.out.printf("Resultado: " + multiplicacao);
    } else if (op.equals("/")) {
        double divisao = (num1 / num2);
        System.out.printf("Resultado: " + divisao);
    }

    }
}