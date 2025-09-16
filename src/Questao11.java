import java.util.Scanner;
public class Questao11{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o salário que você recebe do trabalho atualmente: ");
        double salario = input.nextFloat();

        System.out.println("Digite a quantos anos você trabalha: ");
        double anos = input.nextFloat();

        if(anos > 5) {
            double bonus20 = (salario * 0.20);
            double bonus20final = (bonus20 + salario);

            System.out.printf("Seu bônus é de: " + bonus20 + "\n");
            System.out.printf("Seu salário com bônus pelos mais de 5 anos trabalhados são: " + bonus20final);
        } else if(anos < 5 & 3 > anos) {
            double bonus15 = (salario * 0.15);
            double bonus15final = (bonus15 + salario);

            System.out.printf("Seu bônus é de: " + bonus15 + "\n");
            System.out.printf("Seu salário com bônus pelos 3, 4 ou 5 anos trabalhados são: " + bonus15final);
        } else if(3 < anos) {
            double bonus10 = (salario * 0.10);
            double bonus10final = (bonus10 + salario);

            System.out.printf("Seu bônus é de: " + bonus10 + "\n");
            System.out.printf("Seu salário com bônus pelo 1,2 e 3 anos trabalhados são: " + bonus10final);
        }

    }
}