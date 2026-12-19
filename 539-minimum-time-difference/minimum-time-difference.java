class Solution {
    public int findMinDifference(List<String> timePoints) {
        boolean[] seen = new boolean[1440];

        for (String time : timePoints) {
            int hours = Integer.parseInt(time.substring(0, 2));
            int minutes = Integer.parseInt(time.substring(3));
            int total = hours * 60 + minutes;

            if (seen[total]) {
                return 0;
            }

            seen[total] = true;
        }

        int first = -1, prev = -1;
        int minDiff = 1440;

        for (int i = 0; i < 1440; i++) {
            if (seen[i]) {
                if (first == -1) {
                    first = i;
                }

                if (prev != -1) {
                    minDiff = Math.min(minDiff, i - prev);
                }

                prev = i;
            }
        }

        return Math.min(minDiff, 1440 - prev + first);
    }
}