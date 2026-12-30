import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] heights = new int[9];

        for (int i = 0; i < 9; i++) {
            heights[i] = sc.nextInt();
        }
        
        Arrays.sort(heights);
        
        int except1 = -1, except2 = -1;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int sum = 0;
                for (int k = 0; k < 9; k++) {
                    if (k != i && k != j) {
                        sum += heights[k];
                    }
                }
                if (sum == 100) {
                    except1 = i;
                    except2 = j;
                    break;
                }
            }
            if (except1 != -1 || except2 != -1) {
                break;
            }
        }
        
        for (int i = 0; i < 9; i++) {
            if (i == except1 || i == except2) {
                continue;
            }
            System.out.println(heights[i]);
        }
    }
}