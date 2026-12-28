class Solution {
public:
    int shortestPathBinaryMatrix(vector<vector<int>>& grid) {
        int n = grid.size();
        int m = grid[0].size();

        vector<vector<int>> dist(n,vector<int> (m,1e9));
        queue<pair<int,pair<int,int>>> q;

        q.push({1,{0,0}});
        dist[0][0] = 1;

        //base
        if(grid[0][0] == 1){
            return -1;
        }

        while(!q.empty()){
            auto it = q.front();
            q.pop();
            int dis = it.first;
            int r = it.second.first;
            int c = it.second.second;
            if( r == n-1 && c == m-1){
                return dist[r][c];
            }

            for(int i=-1;i<=1;i++){
                for(int j=-1;j<=1;j++){
                    int row = r + i;
                    int col = c + j;

                    if(row>=0 && row<n && col >=0 && col<m && grid[row][col] == 0 && dis + 1 < dist[row][col]){
                        dist[row][col] = dis+1;
                        q.push({dist[row][col],{row,col}});
                    }
                }
            }
        }

        return -1;
    }
};