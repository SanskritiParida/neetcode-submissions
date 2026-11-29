class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;
        if(image[sr][sc] == color) return image;
        int originalcolor = image[sr][sc];
        dfs(sr,sc,color,originalcolor,image);
        return image;
    }
    public void dfs(int r, int c, int color,int originalcolor ,int[][] image ){
        int n = image.length;
        int m = image[0].length;
        image[r][c] = color;
          int[] dr = {-1,0,1,0};
          int[] dc = {0,1,0,-1};
          for(int i = 0; i < 4; i++){
            int newr = r + dr[i];
            int newc = c + dc[i];
            if(newr >= 0 && newc >= 0 && newr < n && newc < m && image[newr][newc] == originalcolor){
                dfs(newr,newc,color,originalcolor,image);
            }
          }

    }
}