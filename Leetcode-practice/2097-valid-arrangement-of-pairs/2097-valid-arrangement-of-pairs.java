import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, ArrayDeque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>(); // out - in

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            degree.merge(u, 1, Integer::sum);
            degree.merge(v, -1, Integer::sum);
        }

        // find start node
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : degree.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        // Hierholzer's algorithm (iterative)
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();
            ArrayDeque<Integer> nbrs = graph.get(node);
            if (nbrs != null && !nbrs.isEmpty()) {
                stack.push(nbrs.poll());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int m = pairs.length;
        int[][] res = new int[m][2];
        for (int i = 0; i < m; i++) {
            res[i][0] = path.get(i);
            res[i][1] = path.get(i + 1);
        }
        return res;
    }
}