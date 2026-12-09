class Solution {
    public int minimumEffortPath(int[][] h) {
        int n=h.length;
        int m=h[0].length;
        int[][] dis=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dis[i][j]=Integer.MAX_VALUE;
            }
        }
        dis[0][0]=0;
        PriorityQueue<int[]> pq=new PriorityQueue<>(
            (a,b)-> Integer.compare(a[2],b[2])
        );
        pq.add(new int[]{0,0,0});
        int[] dr={-1,1,0,0};
        int[] dc={0,0,-1,1};
        while(!pq.isEmpty()){
            int[] curr=pq.poll();
            int r=curr[0];
            int c=curr[1];
            int ef=curr[2];
            if(ef>dis[r][c]) continue;
            if(r==n-1 && c==m-1) return ef;

            for(int i=0;i<4;i++){
                int nr=r+dr[i];
                int nc=c+dc[i];

                if(nr>=0&&nr<n&&nc>=0&&nc<m){
                    int diff=Math.abs(h[r][c]-h[nr][nc]);
                    int nef=Math.max(ef,diff);
                    if(nef<dis[nr][nc]){
                        dis[nr][nc]=nef;
                        pq.add(new int[]{nr,nc,nef});
                    }
                }
            }
            
        }
        return 0;
    }
}