import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a primeira palavra: ");
        String primeiraPalavra = scanner.nextLine();

        System.out.print("Digite a segunda palavra: ");
        String segundaPalavra = scanner.nextLine();

        if (primeiraPalavra.compareTo(segundaPalavra) < 0){
            System.out.println(primeiraPalavra + "\n" + segundaPalavra);
        }

        else if (primeiraPalavra.compareTo(segundaPalavra) > 0){
            System.out.println(segundaPalavra + "\n" + primeiraPalavra);
        }

        else {
            System.out.println("As palavras são iguais");
        }

        if (primeiraPalavra.length() > segundaPalavra.length()){
            System.out.println("A palavra " + primeiraPalavra + " tem mais caracteres");
        }
        else if (primeiraPalavra.length() < segundaPalavra.length()){
            System.out.println("A palavra " + segundaPalavra + " tem mais caracteres");
        }
        else {
            System.out.println("As palavras tem o mesmo número de caracteres");
        }

    }
}
