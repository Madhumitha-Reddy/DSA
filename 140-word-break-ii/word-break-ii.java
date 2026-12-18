class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();

        return solve(s, 0, words, memo);
    }

    private List<String> solve(String s, int start, Set<String> words,
                               Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> result = new ArrayList<>();

        if (start == s.length()) {
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);

            if (words.contains(word)) {
                List<String> remaining = solve(s, end, words, memo);

                for (String sentence : remaining) {
                    result.add(word + (sentence.isEmpty() ? "" : " " + sentence));
                }
            }
        }

        memo.put(start, result);
        return result;
    }
}