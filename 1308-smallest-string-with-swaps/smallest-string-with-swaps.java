import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1), parent, size);
        }

        List<Character>[] groups = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);

            if (groups[root] == null) {
                groups[root] = new ArrayList<>();
            }

            groups[root].add(s.charAt(i));
        }

        for (int i = 0; i < n; i++) {
            if (groups[i] != null) {
                Collections.sort(groups[i]);
            }
        }

        int[] index = new int[n];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);

            result.append(groups[root].get(index[root]));
            index[root]++;
        }

        return result.toString();
    }

    private int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }

    private void union(int x, int y, int[] parent, int[] size) {
        int rootX = find(x, parent);
        int rootY = find(y, parent);

        if (rootX == rootY) {
            return;
        }

        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }
    }
}