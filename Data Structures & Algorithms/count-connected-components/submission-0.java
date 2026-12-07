class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        boolean[] visit = new boolean[n];
        int components = 0;
        for (int i=0; i<n; i++)
            adj.add(new ArrayList<>());
        for (int i=0; i<edges.length; i++) {
            int[] edge = edges[i];
            int v = edge[0];
            int u = edge[1];

            adj.get(v).add(u);
            adj.get(u).add(v);
        }
        for (int i=0; i<n; i++) {
            if (!visit[i]) {
                bfs(i, adj, n, visit);
                components++;
            }
        }
        return components;
    }

    static void bfs(int idx, List<List<Integer>> adj, int n, boolean[] visit) {
        Queue<Integer> q = new ArrayDeque<>();
        q.add(idx);
        visit[idx] = true;

        while (!q.isEmpty()) {
            int node = q.remove();
            for (int ele : adj.get(node)) {
                if (!visit[ele]) {
                    q.add(ele);
                    visit[ele] = true;
                }
            }
        }
    }
}
