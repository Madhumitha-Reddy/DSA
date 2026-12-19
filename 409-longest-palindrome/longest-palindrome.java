class Solution {
    public int longestPalindrome(String s) {
        int[] freq = new int[128];
        int length = 0;

        for (char ch : s.toCharArray()) {
            freq[ch]++;
        }

        for (int count : freq) {
            length += (count / 2) * 2;
        }

        if (length < s.length()) {
            length++;
        }

        return length;
    }
}