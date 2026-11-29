class Solution {
    public int countComponents(int n, int[][] edges) {
      boolean[] vis = new boolean[n];
      ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
      for(int i = 0; i < n; i++){
        adj.add(new ArrayList<>());
      }
      for(int[] edge : edges){
        int u = edge[0];
        int v = edge[1];
        adj.get(u).add(v);
        adj.get(v).add(u);
      }
      int cnt = 0;
      for(int i = 0; i < n; i++){
        if(!vis[i]){
          cnt++;
          dfs(i,edges,vis,adj);
        }
      }
      return cnt;
    }
    public void dfs(int v,int[][] edges,boolean[] vis,ArrayList<ArrayList<Integer>> adj){
        vis[v] = true;
        for(int neigh : adj.get(v)){
            if(!vis[neigh]){
                dfs(neigh,edges,vis,adj);
            }
        }
    }
}
