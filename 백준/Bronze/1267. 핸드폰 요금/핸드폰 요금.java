import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int[] callTimes = new int[N];

        int Y = 0;
        int M = 0;

        for (int i = 0; i < N; i++) {
            callTimes[i] = sc.nextInt();
            callTimes[i] += 1;
            Y += 10 * (callTimes[i] / 30);
            if (callTimes[i] % 30 != 0) {
                Y += 10;
            }

            M += 15 * (callTimes[i] / 60);
            if (callTimes[i] % 60 != 0) {
                M += 15;
            }
        }

        if (Y < M) {
            System.out.print("Y " + Y);
        } else if (M < Y) {
            System.out.print("M " + M);
        } else if (Y == M) {
            System.out.print("Y M " + Y);
        }
    }
}