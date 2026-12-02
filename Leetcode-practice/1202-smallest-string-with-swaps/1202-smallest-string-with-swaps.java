import java.util.*;

class Solution {
    int[] parent;

    int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    void union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa != pb) parent[pa] = pb;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        // 1. Build groups
        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        // 2. Collect characters of each group (indices come in increasing order)
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }

        // 3. Sort chars in each group and place back at the group's indices
        char[] res = new char[n];
        for (List<Integer> idxList : groups.values()) {
            char[] chars = new char[idxList.size()];
            for (int i = 0; i < idxList.size(); i++) {
                chars[i] = s.charAt(idxList.get(i));
            }
            Arrays.sort(chars);
            for (int i = 0; i < idxList.size(); i++) {
                res[idxList.get(i)] = chars[i];
            }
        }

        return new String(res);
    }
}