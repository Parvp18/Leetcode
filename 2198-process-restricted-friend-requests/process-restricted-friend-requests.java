class Solution {
    private int[] parent;

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression (halving)
            x = parent[x];
        }
        return x;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int pu = find(requests[i][0]);
            int pv = find(requests[i][1]);

            // Already in the same group: request is successful
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean ok = true;
            for (int[] r : restrictions) {
                int px = find(r[0]);
                int py = find(r[1]);
                // Merging pu and pv would connect a restricted pair
                if ((px == pu && py == pv) || (px == pv && py == pu)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                parent[pu] = pv; // union
                result[i] = true;
            }
        }

        return result;
    }
}