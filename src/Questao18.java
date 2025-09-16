import java.util.Scanner;
public class Questao18 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o seu peso em (kg): ");
        double peso = input.nextDouble();

        System.out.println("Digite o sua altura em (m): ");
        double altura = input.nextDouble();

        double imc = peso / (altura * altura);

        String classificacao;

        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc >= 18.5 && imc <= 24.9) {
            classificacao = "Peso normal";
        } else if (imc >= 25 && imc <= 29.9) {
            classificacao = "Sobrepeso";
        } else { // imc >= 30
            classificacao = "Obesidade";
        }

        System.out.printf("Seu IMC é: %.2f%n", imc);
        System.out.println("Classificação: " + classificacao);
    }
}