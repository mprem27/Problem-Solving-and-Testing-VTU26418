
import java.util.*;
public class CircularPalindromes10 {
    public static List<Integer> circularPalindromes(String s) {

    int n = s.length();
    List<Integer> ans = new ArrayList<>();

    for (int i = 0; i < n; i++) {

        String rotated = s.substring(i) + s.substring(0, i);
        ans.add(longestPalindrome(rotated));

    }

    return ans;
}

private static int longestPalindrome(String s) {

    int max = 1;

    for (int i = 0; i < s.length(); i++) {

        int l = i, r = i;
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            max = Math.max(max, r - l + 1);
            l--;
            r++;
        }

        l = i;
        r = i + 1;
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            max = Math.max(max, r - l + 1);
            l--;
            r++;
        }
    }

    return max;
}
}
