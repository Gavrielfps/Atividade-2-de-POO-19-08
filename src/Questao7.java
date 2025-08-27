import java.util.Scanner;
public class Questao7 {
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);

    System.out.println("Digite o preço original do produto: ");
    double preco = input.nextDouble();

    System.out.println("Digite o código de pagamento ( 1 - A vista / 2 - A prazo): ");
    int pagamento = input.nextInt();

    if (pagamento == 1){
        double valorfinal = preco - (preco * 0.10);
        System.out.println("O valor final do produto a vista com o desconto ficou por: " + valorfinal);
    } else if ( pagamento == 2) {
        double valorfinal = preco + (preco * 0.10);
        System.out.println("O valor final do produto a prazo com acrescimo ficou por: " + valorfinal);
    } else {
        System.out.println("Erro Código Inválido!");
        }
    }
}