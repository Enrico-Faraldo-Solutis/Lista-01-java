import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        Integer n = Integer.parseInt(scanner.nextLine());

        for (int i = 2; i <= n; i++) {
            int divisores = 0;

            for (int j = 1; j <= i; j++){
                if (i % j == 0){
                    divisores++;
                }
            }

            if (divisores == 2){
                System.out.println(i);
            }
        }

    }
}
