import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        String[] diasDaSemana = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo"};

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número de 1 a 7: ");
        Integer dia = Integer.parseInt(scanner.nextLine());

        if (1 <= dia && dia <= 7) {
            System.out.println("Dia: " + diasDaSemana[dia - 1]);
        }

        else {
            System.out.println("Digite um número válido!");
        }
    }
}
