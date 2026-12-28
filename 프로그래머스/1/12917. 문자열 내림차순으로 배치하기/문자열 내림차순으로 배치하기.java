import java.util.Arrays;

class Solution {
    public String solution(String s) {
        String[] list = s.split("");
        Arrays.sort(list);

        StringBuilder sb = new StringBuilder();
        for (String elem : list) {
            sb.append(elem);
        }

        return sb.reverse().toString();
    }
}