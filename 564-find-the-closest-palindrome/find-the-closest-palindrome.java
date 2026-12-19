class Solution {
    public String nearestPalindromic(String n) {
        int len = n.length();
        long num = Long.parseLong(n);
        long prefix = Long.parseLong(n.substring(0, (len + 1) / 2));

        Set<Long> candidates = new HashSet<>();

        candidates.add((long) Math.pow(10, len - 1) - 1);
        candidates.add((long) Math.pow(10, len) + 1);

        for (long i = prefix - 1; i <= prefix + 1; i++) {
            String left = String.valueOf(i);
            StringBuilder right = new StringBuilder(left);

            if (len % 2 == 1) {
                right.deleteCharAt(right.length() - 1);
            }

            candidates.add(Long.parseLong(left + right.reverse()));
        }

        candidates.remove(num);

        long ans = -1;

        for (long candidate : candidates) {
            if (ans == -1 ||
                Math.abs(candidate - num) < Math.abs(ans - num) ||
                (Math.abs(candidate - num) == Math.abs(ans - num) &&
                 candidate < ans)) {
                ans = candidate;
            }
        }

        return String.valueOf(ans);
    }
}