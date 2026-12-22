class Pair{
    int row;
    int col;
    Pair(int row,int col){
        this.row=row;
        this.col=col;
    }
}
class Solution{
    public int orangesRotting(int[][] grid) {
         int n=grid.length;
         int m=grid[0].length;
         Queue<Pair> q=new LinkedList<>();
         int fresh=0;
         for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new Pair(i,j));
                }
                else if(grid[i][j]==1){
                    fresh++;
                }
            }
         }
         int[] dr={-1,1,0,0};
         int[] dc={0,0,-1,1};
         int l=0;
         while(!q.isEmpty() && fresh>0){
            int s=q.size();
            for(int i=0;i<s;i++){
                Pair p=q.poll();
                int r=p.row;
                int c=p.col;
                for(int d=0;d<4;d++){
                    int nr=r+dr[d];
                    int nc=c+dc[d];

                    if(nr>=0&&nr<n&&nc>=0&&nc<m&&grid[nr][nc]==1){
                        grid[nr][nc]=2;
                        q.add(new Pair(nr,nc));
                        fresh--;
                    }
                }
            }
            l++;
         }
        if(fresh==0) return l;
        else return -1;
    }
}
