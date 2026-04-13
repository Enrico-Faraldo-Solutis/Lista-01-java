public class ExercicioExtra {
    public static void main(String[] args) {
        int x = 13;
        int y = (x % 2 == 0) ? x / 2 : (3 * x) + 1;
        System.out.println(y);
        x = y;

        while (y != 1) {
            y = (x % 2 == 0) ? x / 2 : (3 * x) + 1;
            System.out.println(y);
            x = y;
        }

    }
}
