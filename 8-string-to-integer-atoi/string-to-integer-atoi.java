class Solution {
    public int myAtoi(String s) {

        int i = 0;
        int n = s.length();
        int sign = 1;
        long num = 0;

        // Ignore leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Check the sign
        if (i < n && (s.charAt(i) == '-' ||
                      s.charAt(i) == '+')) {

            if (s.charAt(i) == '-') {
                sign = -1;
            }

            i++;
        }

        // Read consecutive digits
        while (i < n && s.charAt(i) >= '0' &&
                        s.charAt(i) <= '9') {

            int digit = s.charAt(i) - '0';

            num = num * 10 + digit;

            // Check overflow
            if (num * sign > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }

            // Check underflow
            if (num * sign < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }

            i++;
        }

        return (int)(num * sign);
    }
}