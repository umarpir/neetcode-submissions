class Solution {
     public int countComponents(int n, int[][] edges) {

        //index =  node, list = its neighbors ( including parent )
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge: edges){
            int node = edge[1];
            int parent = edge[0];

            adj.get(node).add(parent);
            adj.get(parent).add(node);
        }

        boolean[] seen = new boolean[n];
        int components = 0;

        for(int i = 0; i < n; i++){
            if(!seen[i]){
                components++;
                Queue<Integer> q = new ArrayDeque<>();
                q.offer(i);
                seen[i] = true;
                while (!q.isEmpty()){
                    int current = q.poll();
                    for(int nei: adj.get(current)){
                        if(!seen[nei]){
                            seen[nei] = true;
                            q.offer(nei);
                        }
                    }
                }
            }
        }

        return components;
    }
}
