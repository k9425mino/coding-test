import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long A = sc.nextLong();
        long B = sc.nextLong();

        long bigger, smaller;
        if (A >= B) {
            bigger = A;
            smaller = B;
        } else {
            bigger = B;
            smaller = A;
        }

        int diff;
        if (A != B) {
            diff = (int) (bigger - smaller - 1);
        } else {
            diff = 0;
        }
        System.out.println(diff);

        if (diff >= 1) {
            Long[] numbers = new Long[diff];

            for (int i = 0; i < diff; i++) {
                numbers[i] = smaller + 1 + i;
            }

            for (int i = 0; i < diff; i++) {
                System.out.print(numbers[i]);
                System.out.print(" ");
            }
        }
    }
}