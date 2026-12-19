class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);

            graph.computeIfAbsent(a, x -> new HashMap<>()).put(b, values[i]);
            graph.computeIfAbsent(b, x -> new HashMap<>()).put(a, 1.0 / values[i]);
        }

        double[] result = new double[queries.size()];

        for (int i = 0; i < queries.size(); i++) {
            String a = queries.get(i).get(0);
            String b = queries.get(i).get(1);

            if (!graph.containsKey(a) || !graph.containsKey(b)) {
                result[i] = -1.0;
            } else {
                result[i] = dfs(a, b, graph, new HashSet<>());
            }
        }

        return result;
    }

    private double dfs(String curr, String target,
                       Map<String, Map<String, Double>> graph,
                       Set<String> visited) {
        if (curr.equals(target)) {
            return 1.0;
        }

        visited.add(curr);

        for (String next : graph.get(curr).keySet()) {
            if (!visited.contains(next)) {
                double ans = dfs(next, target, graph, visited);

                if (ans != -1.0) {
                    return graph.get(curr).get(next) * ans;
                }
            }
        }

        return -1.0;
    }
}