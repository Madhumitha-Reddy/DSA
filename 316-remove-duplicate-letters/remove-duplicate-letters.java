class Solution {
    public String removeDuplicateLetters(String s) {
        int[] freq = new int[26];
        boolean[] visited = new boolean[26];
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        for (char c : s.toCharArray()) {
            freq[c - 'a']--;

            if (visited[c - 'a']) {
                continue;
            }

            while (sb.length() > 0 &&
                   sb.charAt(sb.length() - 1) > c &&
                   freq[sb.charAt(sb.length() - 1) - 'a'] > 0) {

                char last = sb.charAt(sb.length() - 1);
                visited[last - 'a'] = false;
                sb.deleteCharAt(sb.length() - 1);
            }

            sb.append(c);
            visited[c - 'a'] = true;
        }

        return sb.toString();
    }
}