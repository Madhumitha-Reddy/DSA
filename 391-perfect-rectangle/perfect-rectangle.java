class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        long area = 0;
        Set<String> corners = new HashSet<>();

        for (int[] r : rectangles) {
            minX = Math.min(minX, r[0]);
            minY = Math.min(minY, r[1]);
            maxX = Math.max(maxX, r[2]);
            maxY = Math.max(maxY, r[3]);

            area += (long) (r[2] - r[0]) * (r[3] - r[1]);

            toggle(corners, r[0], r[1]);
            toggle(corners, r[0], r[3]);
            toggle(corners, r[2], r[1]);
            toggle(corners, r[2], r[3]);
        }

        if (corners.size() != 4 ||
            !corners.contains(minX + "," + minY) ||
            !corners.contains(minX + "," + maxY) ||
            !corners.contains(maxX + "," + minY) ||
            !corners.contains(maxX + "," + maxY)) {
            return false;
        }

        return area == (long) (maxX - minX) * (maxY - minY);
    }

    private void toggle(Set<String> corners, int x, int y) {
        String key = x + "," + y;

        if (!corners.add(key)) {
            corners.remove(key);
        }
    }
}