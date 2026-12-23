class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n - 1){
            return false;
        }

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        boolean[] visited = new boolean[n];

        for(int[] edge: edges){
            int node = edge[0];
            int parent = edge[1];
            
            adj.get(node).add(parent);
            adj.get(parent).add(node);
        }

        visited[0] = true;
        int visitedNodes = 1;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, -1});
        
        while(!q.isEmpty()){
            int[] current = q.poll();
            int node = current[0];
            int parent = current[1];
            
            for(int nb : adj.get(node)){
                
                if(nb == parent){
                    continue;
                }
                if(visited[nb]){
                    return false;
                }
                
                visited[nb] = true;
                visitedNodes++;
                q.offer(new int[]{nb, node});
            }
        }
        
        return visitedNodes == n;
    }
}
