import java.util.Arrays;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int len = commands.length;
        int[] answer = new int[len];

        for (int n = 0; n < len; n++) {
            int i = commands[n][0];
            int j = commands[n][1];
            int k = commands[n][2];

            int[] temp = Arrays.copyOfRange(array, i - 1, j);
            Arrays.sort(temp);

            answer[n] = temp[k - 1];
        }
        
        return answer;
    }
}