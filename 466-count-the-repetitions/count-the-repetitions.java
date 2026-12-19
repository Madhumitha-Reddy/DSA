class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        if (n1 == 0) {
            return 0;
        }

        Map<Integer, int[]> map = new HashMap<>();

        int count1 = 0;
        int count2 = 0;
        int index = 0;

        while (count1 < n1) {
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) == s2.charAt(index)) {
                    index++;

                    if (index == s2.length()) {
                        index = 0;
                        count2++;
                    }
                }
            }

            count1++;

            if (map.containsKey(index)) {
                int[] prev = map.get(index);

                int cycle1 = count1 - prev[0];
                int cycle2 = count2 - prev[1];

                int repeat = (n1 - count1) / cycle1;

                count1 += repeat * cycle1;
                count2 += repeat * cycle2;
            } else {
                map.put(index, new int[]{count1, count2});
            }
        }

        return count2 / n2;
    }
}