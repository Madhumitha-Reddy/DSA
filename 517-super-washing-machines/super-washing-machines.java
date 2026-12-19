class Solution {
    public int findMinMoves(int[] machines) {
        int n = machines.length;
        int sum = 0;

        for (int machine : machines) {
            sum += machine;
        }

        if (sum % n != 0) {
            return -1;
        }

        int target = sum / n;
        int balance = 0;
        int moves = 0;

        for (int machine : machines) {
            int diff = machine - target;
            balance += diff;

            moves = Math.max(moves, Math.max(Math.abs(balance), diff));
        }

        return moves;
    }
}