class Pair{
    int r;
    int c;

    public Pair(int r, int c){
        this.r = r;
        this.c = c;
    }
}
class Solution {
    public void bfs(int r, int c, char[][] grid, int n, int m, boolean[][] vis){
        Queue<Pair> qu = new ArrayDeque<>();
        qu.offer(new Pair(r, c));
        vis[r][c] = true;

        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};
        while(!qu.isEmpty()){
            Pair p = qu.poll();

            for(int i=0; i<4; i++){
                int nr = p.r + drow[i];
                int nc = p.c + dcol[i];

                if(nr>=0 && nr<n && nc>=0 && nc<m && grid[nr][nc]=='1' && vis[nr][nc]==false){
                    qu.offer(new Pair(nr, nc));
                    vis[nr][nc] = true;
                }
            }
        }

    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];
        int cnt = 0;
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j]=='1' && vis[i][j]==false){
                    bfs(i, j, grid, n, m, vis);
                    cnt++;
                }
            }
        }

        return cnt;
    }
}
