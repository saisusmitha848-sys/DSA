
public class LongestSubstring {
    public static void main(String[] args) {

        String s = "abcabcbb";

        int[] last = new int[256];

        for (int i = 0; i < 256; i++) {
            last[i] = -1;
        }

        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if (last[ch] >= left) {
                left = last[ch] + 1;
            }

            last[ch] = right;

            int length = right - left + 1;

            max = Math.max(max, length);
        }

        System.out.println(max);
    }
}
