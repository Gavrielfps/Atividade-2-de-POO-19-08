import java.util.Scanner;
public class Questao9 {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Digite o valor do primeiro lado do triângulo: ");
    double lado1 = input.nextDouble();

    System.out.println("Digite o valor do segundo lado do triângulo: ");
    double lado2 = input.nextDouble();

    System.out.println("Digite o valor do terceiro lado do triângulo: ");
    double lado3 = input.nextDouble();

    if ((lado1 + lado2 <= lado3) || (lado2 + lado3 <= lado1) || (lado1 + lado3 <= lado2)) {
        System.out.println("Seu triâgulo é Isósceles: dois lados iguais.");
    } else if (lado1 == lado2 && lado2 == lado3) {
        System.out.println("Seu triângulo é Equilátero: todos os lados iguais.");
    } else {
        System.out.println("Seu triângulo é Escaleno: todos os lados diferentes.");
    }
    }
}