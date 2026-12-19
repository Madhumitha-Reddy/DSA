class Solution {
    private Map<String, Integer> memo = new HashMap<>();

    public int findMinStep(String board, String hand) {
        int[] count = new int[26];

        for (char ch : hand.toCharArray()) {
            count[ch - 'A']++;
        }

        int ans = dfs(board, count);

        return ans == 6 ? -1 : ans;
    }

    private int dfs(String board, int[] count) {
        board = shrink(board);

        if (board.isEmpty()) {
            return 0;
        }

        String key = board + Arrays.toString(count);

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int ans = 6;

        for (int i = 0; i <= board.length(); i++) {
            for (char ch : new char[]{'R', 'Y', 'B', 'G', 'W'}) {
                int c = ch - 'A';

                if (count[c] == 0) {
                    continue;
                }

                if (i > 0 && board.charAt(i - 1) == ch) {
                    continue;
                }

                boolean useful = false;

                if (i < board.length() && board.charAt(i) == ch) {
                    useful = true;
                }

                if (i > 0 && i < board.length() &&
                    board.charAt(i - 1) == board.charAt(i) &&
                    board.charAt(i) != ch) {
                    useful = true;
                }

                if (!useful) {
                    continue;
                }

                count[c]--;

                String next = board.substring(0, i) + ch + board.substring(i);

                ans = Math.min(ans, 1 + dfs(next, count));

                count[c]++;
            }
        }

        memo.put(key, ans);

        return ans;
    }

    private String shrink(String board) {
        int i = 0;

        while (i < board.length()) {
            int j = i + 1;

            while (j < board.length() &&
                   board.charAt(i) == board.charAt(j)) {
                j++;
            }

            if (j - i >= 3) {
                return shrink(board.substring(0, i) + board.substring(j));
            }

            i = j;
        }

        return board;
    }
}