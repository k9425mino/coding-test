import java.util.ArrayList;
import java.util.Comparator;

class Solution {
    public long solution(long n) {
        long answer = 0;
        ArrayList<Long> list = new ArrayList<>();
        while (n > 0) {
            list.add(n % 10);
            n /= 10;
        }
        list.sort(Comparator.reverseOrder());
        for (long i : list) {
            answer *= 10;
            answer += i;
        }
        return answer;
    }
}