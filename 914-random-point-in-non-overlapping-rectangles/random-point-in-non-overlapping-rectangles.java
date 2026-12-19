class Solution {
    private int[][] rects;
    private int[] prefix;
    private Random random;

    public Solution(int[][] rects) {
        this.rects = rects;
        prefix = new int[rects.length];
        random = new Random();

        int total = 0;

        for (int i = 0; i < rects.length; i++) {
            int[] r = rects[i];

            total += (r[2] - r[0] + 1) * (r[3] - r[1] + 1);
            prefix[i] = total;
        }
    }

    public int[] pick() {
        int target = random.nextInt(prefix[prefix.length - 1]) + 1;

        int left = 0;
        int right = prefix.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (prefix[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        int[] r = rects[left];

        int x = r[0] + random.nextInt(r[2] - r[0] + 1);
        int y = r[1] + random.nextInt(r[3] - r[1] + 1);

        return new int[]{x, y};
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(rects);
 * int[] param_1 = obj.pick();
 */