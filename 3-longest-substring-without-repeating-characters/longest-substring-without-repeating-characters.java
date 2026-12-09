
import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        int n = s.length();

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int max = 0;

        for (int right = 0; right < n; right++) {

            // Remove duplicate characters
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            // Add current character
            set.add(s.charAt(right));

            // Update maximum length
            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}
