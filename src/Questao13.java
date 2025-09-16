import java.util.Scanner;
public class Questao13{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Digite o peso da sua encomenda em (KG): ");
    float peso = input.nextFloat();
    System.out.println("Digite a distância da sua encomenda: ");
    float distancia = input.nextFloat();

    if(peso >= 1) {
        double frete = 10.00 + 0.50 * (distancia);
        System.out.printf("Seu frete ficou por: %.2f\n", frete);
    } else if(peso <= 1 || peso >= 5) {
        double frete2 = 15.00 + 0.80 * (distancia);
        System.out.printf("Seu frete ficou por: %.2f\n", frete2);
    } else if(peso > 5) {
        double frete3 = 20.00 + 1 * (distancia);
        System.out.printf("Seu frete ficou por: %.2f\n", frete3);
    }
    }
}