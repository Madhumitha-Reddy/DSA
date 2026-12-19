class Solution {
    public boolean makesquare(int[] matchsticks) {
        int sum = 0;

        for (int i = 0; i < matchsticks.length; i++) {
            sum += matchsticks[i];
        }

        if (matchsticks.length < 4 || sum % 4 != 0) {
            return false;
        }

        int target = sum / 4;

        Arrays.sort(matchsticks);

        if (matchsticks[matchsticks.length - 1] > target) {
            return false;
        }

        return dfs(matchsticks, matchsticks.length - 1, new int[4], target);
    }

    private boolean dfs(int[] matchsticks, int index, int[] sides, int target) {
        if (index < 0) {
            return true;
        }

        for (int i = 0; i < 4; i++) {
            if (sides[i] + matchsticks[index] <= target) {
                sides[i] += matchsticks[index];

                if (dfs(matchsticks, index - 1, sides, target)) {
                    return true;
                }

                sides[i] -= matchsticks[index];
            }

            if (sides[i] == 0) {
                break;
            }
        }

        return false;
    }
}