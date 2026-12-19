class RandomizedCollection {
    private List<Integer> list;
    private Map<Integer, Set<Integer>> map;
    private Random random;

    public RandomizedCollection() {
        list = new ArrayList<>();
        map = new HashMap<>();
        random = new Random();
    }

    public boolean insert(int val) {
        boolean exists = map.containsKey(val);

        map.computeIfAbsent(val, x -> new LinkedHashSet<>())
           .add(list.size());

        list.add(val);

        return !exists;
    }

    public boolean remove(int val) {
        if (!map.containsKey(val)) {
            return false;
        }

        int index = map.get(val).iterator().next();
        int lastIndex = list.size() - 1;
        int last = list.get(lastIndex);

        map.get(val).remove(index);

        if (index != lastIndex) {
            list.set(index, last);
            map.get(last).remove(lastIndex);
            map.get(last).add(index);
        }

        list.remove(lastIndex);

        if (map.get(val).isEmpty()) {
            map.remove(val);
        }

        return true;
    }

    public int getRandom() {
        return list.get(random.nextInt(list.size()));
    }
}
/**
 * Your RandomizedCollection object will be instantiated and called as such:
 * RandomizedCollection obj = new RandomizedCollection();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */