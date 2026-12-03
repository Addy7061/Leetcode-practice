import java.util.*;

class Solution {
    private List<Integer> topoSort(int total, List<List<Integer>> adj, int[] indeg) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < total; i++) {
            if (indeg[i] == 0) q.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--indeg[v] == 0) q.offer(v);
            }
        }
        // cycle hai toh size match nahi karega
        return order.size() == total ? order : new ArrayList<>();
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: bina group wale items ko unique group do
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }

        // Step 2: graphs banao
        List<List<Integer>> itemAdj = new ArrayList<>();
        List<List<Integer>> groupAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) itemAdj.add(new ArrayList<>());
        for (int i = 0; i < m; i++) groupAdj.add(new ArrayList<>());

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[m];

        for (int i = 0; i < n; i++) {
            for (int j : beforeItems.get(i)) {
                itemAdj.get(j).add(i);
                itemIndeg[i]++;
                if (group[j] != group[i]) {
                    groupAdj.get(group[j]).add(group[i]);
                    groupIndeg[group[i]]++;
                }
            }
        }

        // Step 3: dono ko topo sort karo
        List<Integer> itemOrder = topoSort(n, itemAdj, itemIndeg);
        if (itemOrder.isEmpty()) return new int[0];

        List<Integer> groupOrder = topoSort(m, groupAdj, groupIndeg);
        if (groupOrder.isEmpty()) return new int[0];

        // Step 4: items ko group ke bucket mein daalo (item order mein)
        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i < m; i++) bucket.add(new ArrayList<>());
        for (int item : itemOrder) bucket.get(group[item]).add(item);

        // Step 5: group order mein jod do
        int[] ans = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : bucket.get(g)) ans[idx++] = item;
        }
        return ans;
    }
}