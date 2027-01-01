import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int[] counts = new int[26];

        int len = s.length();
        for (int i = 0; i < len; i++) {
            counts[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            System.out.print(counts[i]);
            System.out.print(" ");
        }
    }
}