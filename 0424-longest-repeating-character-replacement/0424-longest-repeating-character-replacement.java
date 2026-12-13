class Solution {
    public int characterReplacement(String s, int k) {
        int maxlen = 0;

        // Try making the longest streak for each uppercase letter 'A' to 'Z'
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            int len = 0;      // current window length
            int replaced = 0; // replacements used in current window
            int left = 0;

            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) != ch) {
                    replaced++;
                }

                // If we used more than k replacements, shrink from the left
                while (replaced > k) {
                    if (s.charAt(left) != ch) {
                        replaced--;
                    }
                    left++;
                }

                len = i - left + 1;
                maxlen = Math.max(maxlen, len);
            }
        }

        return maxlen;
    }
}