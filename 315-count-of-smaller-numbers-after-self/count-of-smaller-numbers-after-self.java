class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int[] bit = new int[n + 1];
        Integer[] result = new Integer[n];

        for (int i = n - 1; i >= 0; i--) {
            int rank = Arrays.binarySearch(sorted, nums[i]) + 1;

            result[i] = query(bit, rank - 1);
            update(bit, rank);
        }

        return Arrays.asList(result);
    }

    private void update(int[] bit, int index) {
        while (index < bit.length) {
            bit[index]++;
            index += index & -index;
        }
    }

    private int query(int[] bit, int index) {
        int count = 0;

        while (index > 0) {
            count += bit[index];
            index -= index & -index;
        }

        return count;
    }
}