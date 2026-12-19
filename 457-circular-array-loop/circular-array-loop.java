class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                continue;
            }

            boolean forward = nums[i] > 0;
            int slow = i;
            int fast = i;

            while (true) {
                slow = next(nums, slow, forward);
                fast = next(nums, fast, forward);

                if (fast != -1) {
                    fast = next(nums, fast, forward);
                }

                if (slow == -1 || fast == -1) {
                    break;
                }

                if (slow == fast) {
                    return true;
                }
            }

            int curr = i;

            while (nums[curr] != 0 && (nums[curr] > 0) == forward) {
                int next = ((curr + nums[curr]) % n + n) % n;
                nums[curr] = 0;
                curr = next;
            }
        }

        return false;
    }

    private int next(int[] nums, int index, boolean forward) {
        if (nums[index] == 0 || (nums[index] > 0) != forward) {
            return -1;
        }

        int n = nums.length;
        int next = ((index + nums[index]) % n + n) % n;

        return next == index ? -1 : next;
    }
}