class LFUCache {
    private int capacity;
    private int minFreq;
    private Map<Integer, Integer> values;
    private Map<Integer, Integer> frequencies;
    private Map<Integer, LinkedHashSet<Integer>> groups;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        minFreq = 0;
        values = new HashMap<>();
        frequencies = new HashMap<>();
        groups = new HashMap<>();
    }

    public int get(int key) {
        if (!values.containsKey(key)) {
            return -1;
        }

        int freq = frequencies.get(key);
        groups.get(freq).remove(key);

        if (groups.get(freq).isEmpty()) {
            groups.remove(freq);

            if (minFreq == freq) {
                minFreq++;
            }
        }

        frequencies.put(key, freq + 1);

        groups.computeIfAbsent(freq + 1, x -> new LinkedHashSet<>())
              .add(key);

        return values.get(key);
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        if (values.containsKey(key)) {
            values.put(key, value);
            get(key);
            return;
        }

        if (values.size() == capacity) {
            int removeKey = groups.get(minFreq).iterator().next();

            groups.get(minFreq).remove(removeKey);

            if (groups.get(minFreq).isEmpty()) {
                groups.remove(minFreq);
            }

            values.remove(removeKey);
            frequencies.remove(removeKey);
        }

        values.put(key, value);
        frequencies.put(key, 1);

        minFreq = 1;

        groups.computeIfAbsent(1, x -> new LinkedHashSet<>())
              .add(key);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */