class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        TreeSet<Integer> left = new TreeSet<>((a, b) ->
            nums[a] == nums[b] ? Integer.compare(a, b) :
            Integer.compare(nums[a], nums[b])
        );

        TreeSet<Integer> right = new TreeSet<>(left.comparator());

        double[] result = new double[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            if (i >= k) {
                if (!left.remove(i - k)) {
                    right.remove(i - k);
                }
            }

            left.add(i);
            right.add(left.pollLast());

            while (left.size() < right.size()) {
                left.add(right.pollFirst());
            }

            if (i >= k - 1) {
                if (k % 2 == 0) {
                    result[i - k + 1] =
                        ((double) nums[left.last()] + nums[right.first()]) / 2.0;
                } else {
                    result[i - k + 1] = nums[left.last()];
                }
            }
        }

        return result;
    }
}