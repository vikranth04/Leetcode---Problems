
import java.util.*;

class Solution {
    public int maxVowels(String s, int k) {
        List<Character> list = Arrays.asList('a', 'e', 'i', 'o', 'u');
        int left = 0; int count = 0; int max_count = 0;
        for (int right = 0; right < s.length(); right++) {
            if (list.contains(s.charAt(right))) {
                count++;
            }
            if (right - left + 1 > k) {
                if (list.contains(s.charAt(left))) {
                    count--;
                }
                left++;
            }
            if (right - left + 1 == k) {
                max_count = Math.max(max_count, count);
            }
        }
        return max_count;
    }
}

