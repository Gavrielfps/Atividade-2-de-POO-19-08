import java.util.Scanner;
public class Questao16 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o consumo da sua eneriga em (kWH): ");
        float consumo = input.nextFloat();

        System.out.println("Digite o seu tipo de instalação (R-residencial, C-comercial, I-industrial): ");
        String tipo = input.next();

        if(tipo.equals("R")){
            if(consumo <= 500){
               float calc500 = (float) (0.70 * consumo);
               System.out.printf("Seu total a pagar é de: " + calc500);
            } else if(consumo > 500){
                float calc500maior = (float) (0.85 * consumo);
                System.out.printf("Seu total a pagar é de: " + calc500maior);
            }
        }else if(tipo.equals("C")){
            if(consumo <= 1000){
                float calc1000 = (float) (1.00 * consumo);
                System.out.printf("Seu total a pagar é de: " + calc1000);
            } else if(consumo > 1000){
                float calc1000maior = (float) (1.20 * consumo);
                System.out.printf("Seu total a pagar é de: " + calc1000maior);
            }
        }else if(tipo.equals("I")){
            if(consumo <= 5000){
                float calc5000 = (float) (1.50 * consumo);
                System.out.printf("Seu total a pagar é de: " + calc5000);
            } else if(consumo > 5000){
                float calc5000maior = (float) (2.00 * consumo);
                System.out.printf("Seu total a pagar é de: " + calc5000maior);
            }
        }
    }
}