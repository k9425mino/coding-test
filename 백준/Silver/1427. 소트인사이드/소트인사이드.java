import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String N = sc.nextLine();
        String[] places = N.split("");

        Arrays.sort(places, Collections.reverseOrder());

        StringBuilder sb = new StringBuilder();
        for (String place : places) {
            sb.append(place);
        }

        String answer = sb.toString();

        System.out.print(answer);
    }
}