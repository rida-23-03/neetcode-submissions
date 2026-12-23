class Solution {
    public int findTheCity(int n, int[][] edges, int threshold) {
      int[][] dis=new int[n][n];
      for(int i=0;i<n;i++){
        Arrays.fill(dis[i],Integer.MAX_VALUE);
        dis[i][i]=0;
      }
      for(int[] x:edges){
        int u=x[0];
        int v=x[1];
        int wt=x[2];
        dis[u][v]=wt;
        dis[v][u]=wt;
      }
      for(int k=0;k<n;k++){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(dis[i][k]!=Integer.MAX_VALUE && dis[k][j]!=Integer.MAX_VALUE)
                dis[i][j]=Math.min(dis[i][j],dis[i][k]+dis[k][j]);
            }
        }
      }
      int ans=-1;
      int mincnt=Integer.MAX_VALUE;
      for(int i=0;i<n;i++){
        int cnt=0;
        for(int j=0;j<n;j++){
            if(i==j) continue;
            else if(dis[i][j]<=threshold){
                cnt++;
            }
        }
        if(cnt<=mincnt){
            mincnt=cnt;
            ans=i;
        }
      }
      return ans;

    }
}
