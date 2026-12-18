class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> result = new ArrayList<>();
        Set<String> words = new HashSet<>(wordList);

        if (!words.contains(endWord)) {
            return result;
        }

        Map<String, List<String>> parents = new HashMap<>();
        Queue<String> queue = new LinkedList<>();

        queue.offer(beginWord);
        words.remove(beginWord);

        boolean found = false;

        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            Set<String> visited = new HashSet<>();

            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                char[] arr = word.toCharArray();

                for (int j = 0; j < arr.length; j++) {
                    char original = arr[j];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) {
                            continue;
                        }

                        arr[j] = c;
                        String next = new String(arr);

                        if (!words.contains(next)) {
                            continue;
                        }

                        parents.computeIfAbsent(next, x -> new ArrayList<>())
                               .add(word);

                        if (visited.add(next)) {
                            queue.offer(next);
                        }

                        if (next.equals(endWord)) {
                            found = true;
                        }
                    }

                    arr[j] = original;
                }
            }

            words.removeAll(visited);
        }

        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);
            backtrack(endWord, beginWord, parents, path, result);
        }

        return result;
    }

    private void backtrack(String word, String beginWord,
                           Map<String, List<String>> parents,
                           List<String> path,
                           List<List<String>> result) {
        if (word.equals(beginWord)) {
            List<String> list = new ArrayList<>(path);
            Collections.reverse(list);
            result.add(list);
            return;
        }

        for (String parent : parents.getOrDefault(word, Collections.emptyList())) {
            path.add(parent);
            backtrack(parent, beginWord, parents, path, result);
            path.remove(path.size() - 1);
        }
    }
}