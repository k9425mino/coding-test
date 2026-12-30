import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[7];
        
        int sum = 0;
        int min = 100;
        
        for (int i = 0; i < 7; i++) {
            numbers[i] = sc.nextInt();
            
            if (numbers[i] % 2 == 1) {
                sum += numbers[i];
                if (numbers[i] < min) {
                    min = numbers[i];
                }
            }
        }
        
        if (sum == 0) {
            System.out.println(-1);
        }
        else {
            System.out.println(sum);
            System.out.println(min);
        }
    }
}