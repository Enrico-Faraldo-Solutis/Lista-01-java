import java.math.BigDecimal;
import java.math.BigInteger;

public class Exercicio06 {
    /* public static void main(String[] args) {
        int produtoInt = 15;
        float produtoFloat = 15;

        for (int i = 16; i <= 30; i++){
            if (i % 2 != 0){
                produtoInt *= i;
                produtoFloat *= i;
            }
        }

        System.out.println("Produto int: " + produtoInt);
        System.out.println("Produto float: " + produtoFloat);
    }*/
    // o código acima não funciona, pois o resultado das multiplicações é maior do que o limite
    // de bytes dos tipos int e float


    public static void main(String[] args) {
        BigInteger produtoInt = BigInteger.valueOf(15);
        BigDecimal produtoFloat = BigDecimal.valueOf(15);

        for (int i = 16; i <= 30; i++){
            if (i % 2 != 0){
                produtoInt = produtoInt.multiply(BigInteger.valueOf(i));
                produtoFloat = produtoFloat.multiply(BigDecimal.valueOf(i));
            }
        }

        System.out.println("Produto int: " + produtoInt);
        System.out.println("Produto float: " + produtoFloat);
    }

}
