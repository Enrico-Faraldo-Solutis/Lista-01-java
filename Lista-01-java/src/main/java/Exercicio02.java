import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        Integer a = Integer.parseInt(scanner.nextLine());

        System.out.print("Digite o segundo número: ");
        Integer b = Integer.parseInt(scanner.nextLine());

        if (a > b){
            System.out.println("O maior valor é: " + a);
        }

        else if (b > a){
            System.out.println("O maior valor é: " + b);
        }

        else if (a == b) {
            System.out.println("Os valores são iguais!");
        }

        else {
            System.out.println("ERRO!");
        }
    }
}
