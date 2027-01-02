import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int[] counts = new int[10];

        while (N > 0) {
            counts[N % 10]++;
            N /= 10;
        }

        int temp = (counts[6] >= counts[9]) ?
                counts[9] + (counts[6] - counts[9]) / 2 + (counts[6] - counts[9]) % 2 :
                counts[6] + (counts[9] - counts[6]) / 2 + (counts[9] - counts[6]) % 2;

        counts[6] = temp;
        counts[9] = temp;

        int max = 0;
        for (int i = 0; i < 10; i++) {
            if (counts[i] > max) {
                max = counts[i];
            }
        }

        System.out.print(max);
    }
}