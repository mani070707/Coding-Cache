class Solution {
    public int orangesRotting(int[][] grid) {
        //Bfs
        //time track

        int n = grid.length;
        int m = grid[0].length;

        int ans = 0;
        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 1){
                    ans++;
                }
                if(grid[i][j] == 2){
                    q.offer(new int[]{i,j});
                    vis[i][j] = true;
                }
            }
        }

        if(ans == 0){
            return 0;
        }

        int time = 0;
        int dr[] = {-1,1,0,0};
        int dc[] = {0,0,1,-1};

        while(!q.isEmpty() && ans > 0){
            int size = q.size();

            for(int i=0;i<size;i++){
                int[] node = q.poll();
                int r = node[0];
                int c = node[1];

                for(int d = 0 ;d < 4;d++){
                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if(nr >=0 && nc >=0 && nr < n && nc < m && !vis[nr][nc] && grid[nr][nc] == 1){
                        q.offer(new int[]{nr,nc});
                        vis[nr][nc] = true;
                        ans--;
                    }
                }
            }
            time++;
        }

        return ans == 0 ? time : -1;


    }
}