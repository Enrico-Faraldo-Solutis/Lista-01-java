import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma frase: ");
        String frase = scanner.nextLine();
        String fraseMinuscula = frase.toLowerCase();
        int qtdVogais = 0;
        int qtdConsoantes = 0;
        int qtdEspacos = 0;

        for (int i = 0; i < fraseMinuscula.length(); i++){
           if (fraseMinuscula.charAt(i) == 'a' ||
                   fraseMinuscula.charAt(i) == 'e' ||
                   fraseMinuscula.charAt(i) == 'i' ||
                   fraseMinuscula.charAt(i) == 'o' ||
                   fraseMinuscula.charAt(i) == 'u'){

               qtdVogais++;
           }
           else if (fraseMinuscula.charAt(i) == 'b' ||
                   fraseMinuscula.charAt(i) == 'c' ||
                   fraseMinuscula.charAt(i) == 'd' ||
                   fraseMinuscula.charAt(i) == 'f' ||
                   fraseMinuscula.charAt(i) == 'g' ||
                   fraseMinuscula.charAt(i) == 'h' ||
                   fraseMinuscula.charAt(i) == 'j' ||
                   fraseMinuscula.charAt(i) == 'k' ||
                   fraseMinuscula.charAt(i) == 'l' ||
                   fraseMinuscula.charAt(i) == 'm' ||
                   fraseMinuscula.charAt(i) == 'n' ||
                   fraseMinuscula.charAt(i) == 'p' ||
                   fraseMinuscula.charAt(i) == 'q' ||
                   fraseMinuscula.charAt(i) == 'r' ||
                   fraseMinuscula.charAt(i) == 's' ||
                   fraseMinuscula.charAt(i) == 't' ||
                   fraseMinuscula.charAt(i) == 'v' ||
                   fraseMinuscula.charAt(i) == 'w' ||
                   fraseMinuscula.charAt(i) == 'x' ||
                   fraseMinuscula.charAt(i) == 'y' ||
                   fraseMinuscula.charAt(i) == 'z') {

               qtdConsoantes++;
           } else if (fraseMinuscula.charAt(i) == ' ') {

               qtdEspacos++;
           }
        }

        System.out.println("Vogais = " + qtdVogais + " Consoantes = " + qtdConsoantes + " Espaços = " + qtdEspacos);
    }
}
