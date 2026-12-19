class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Set<String> set = new HashSet<>(Arrays.asList(bank));
        Queue<String> queue = new LinkedList<>();

        queue.offer(startGene);
        set.remove(startGene);

        char[] genes = {'A', 'C', 'G', 'T'};
        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String curr = queue.poll();

                if (curr.equals(endGene)) {
                    return steps;
                }

                char[] arr = curr.toCharArray();

                for (int j = 0; j < arr.length; j++) {
                    char original = arr[j];

                    for (char gene : genes) {
                        arr[j] = gene;
                        String next = new String(arr);

                        if (set.remove(next)) {
                            queue.offer(next);
                        }
                    }

                    arr[j] = original;
                }
            }

            steps++;
        }

        return -1;
    }
}