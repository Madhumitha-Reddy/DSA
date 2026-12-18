class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] result = new int[k];

        for (int i = Math.max(0, k - nums2.length);
             i <= Math.min(k, nums1.length); i++) {

            int[] first = maxArray(nums1, i);
            int[] second = maxArray(nums2, k - i);
            int[] merged = merge(first, second);

            if (greater(merged, 0, result, 0)) {
                result = merged;
            }
        }

        return result;
    }

    private int[] maxArray(int[] nums, int k) {
        int[] stack = new int[k];
        int top = 0;
        int drop = nums.length - k;

        for (int num : nums) {
            while (top > 0 && stack[top - 1] < num && drop > 0) {
                top--;
                drop--;
            }

            if (top < k) {
                stack[top++] = num;
            } else {
                drop--;
            }
        }

        return stack;
    }

    private int[] merge(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0;
        int j = 0;

        for (int k = 0; k < result.length; k++) {
            if (greater(a, i, b, j)) {
                result[k] = a[i++];
            } else {
                result[k] = b[j++];
            }
        }

        return result;
    }

    private boolean greater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }

        return j == b.length ||
               (i < a.length && a[i] > b[j]);
    }
}