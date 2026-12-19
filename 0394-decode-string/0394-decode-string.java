class Solution {
    private int i = 0;

    public String decodeString(String s) {
        StringBuilder result = new StringBuilder();
        int k = 0;

        while (i < s.length()) {
            char ch = s.charAt(i++);

            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0');
            } else if (ch == '[') {
                // Recurse into the bracketed segment; `i` is already past '['
                String inner = decodeString(s);
                while (k-- > 0) {
                    result.append(inner);
                }
                k = 0;
            } else if (ch == ']') {
                // Finish the current bracket level and return to the caller
                return result.toString();
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}