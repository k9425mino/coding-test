class Solution {
    public int solution(int[] array) {
        int answer = 0;
        int len = array.length;
        int temp;
        for (int i = 0; i < len - 1; i++) {
            for (int j = 0; j < len - (i + 1); j++) {
                if (array[j] > array[j + 1]) {
                    temp = array[j + 1];
                    array[j + 1] = array[j];
                    array[j] = temp;
                }
            }
        }
        
        answer = array[len / 2];
        return answer;
    }
}