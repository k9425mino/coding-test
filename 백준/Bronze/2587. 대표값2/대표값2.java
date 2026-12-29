import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] array = new int[5];
        int sum = 0;

        for (int i = 0; i < 5; i++) {
            array[i] = sc.nextInt();
            sum += array[i];
        }

        for (int i = 0; i < 5 - 1; i++) {
            for (int j = 0; j < 5 - (i + 1); j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = temp;
                }
            }
        }

        int average = sum / 5;
        int middle = array[2];

        System.out.println(average);
        System.out.println(middle);
    }
}