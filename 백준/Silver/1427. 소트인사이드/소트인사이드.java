import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        ArrayList<Integer> places = new ArrayList<>();
        while (N > 0) {
            places.add(N % 10);
            N /= 10;
        }

        places.sort(Comparator.reverseOrder());

        int answer = 0;
        for (int place : places) {
            answer *= 10;
            answer += place;
        }

        System.out.print(answer);
    }
}