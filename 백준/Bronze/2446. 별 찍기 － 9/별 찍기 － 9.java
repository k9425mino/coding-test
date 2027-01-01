import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for (int i = 1; i < 2 * N; i++) {
            int star = (i < 2 * N - i) ? 2 * (N - i) + 1 : 2 * (i - N) + 1;
            int space = (N - star / 2) - 1;

            System.out.println(
                    " ".repeat(space)
                            + "*".repeat(star)
            );
        }
    }
}