class Pair{
    int row;
    int col;
    Pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution {
    public void bfs(int i,int j,char[][] grid,int[][] vis,int n,int m){
        Queue<Pair> q=new LinkedList<>();
        q.add(new Pair(i,j));
        int[] dr={-1,1,0,0};
        int[] dc={0,0,-1,1};
        while(!q.isEmpty()){
            Pair p=q.poll();
            int r=p.row;
            int c=p.col;
            for(int d=0;d<4;d++){
                int nr=r+dr[d];
                int nc=c+dc[d];

                if(nr>=0&&nr<n&&nc>=0&&nc<m&&grid[nr][nc]=='1'&& vis[nr][nc]!=1){
                    vis[nr][nc]=1;
                    q.add(new Pair(nr,nc));

                }
            }
        }
    }
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int count=0;
        int[][] vis=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' && vis[i][j]!=1){
                    vis[i][j]=1;
                    count++;
                    bfs(i,j,grid,vis,n,m);
                }
            }
        }
        return count;

    }
}
