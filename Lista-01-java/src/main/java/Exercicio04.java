import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um valor em milhas: ");
        Double milhas = Double.parseDouble(scanner.nextLine());

        Double km = milhas * 1.609;

        System.out.printf("%.4f milhas equivale a %.4f km", milhas, km);
    }
}
