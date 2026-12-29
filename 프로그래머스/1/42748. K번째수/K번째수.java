import java.util.ArrayList;
import java.util.Collections;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        ArrayList<Integer> answer = new ArrayList<>();
        for (int[] command : commands) {
            int i = command[0];
            int j = command[1];
            int k = command[2];
            ArrayList<Integer> list = new ArrayList<>();
            for (int temp = i - 1; temp < j; temp++) {
                list.add(array[temp]);
            }
            Collections.sort(list);
            answer.add(list.get(k - 1));
        }

        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}