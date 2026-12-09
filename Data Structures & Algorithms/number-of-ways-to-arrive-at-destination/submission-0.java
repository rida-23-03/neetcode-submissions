class Solution {
    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<long[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] x:roads){
            int u=x[0];
            int v=x[1];
            int wt=x[2];
            adj.get(x[0]).add(new long[]{x[1],x[2]});
            adj.get(x[1]).add(new long[]{x[0],x[2]});
        }
        long[] dis=new long[n];
        Arrays.fill(dis,Long.MAX_VALUE);
        dis[0]=0;

        PriorityQueue<long[]> pq=new PriorityQueue<>(
            (a,b)-> Long.compare(a[1],b[1])
        );
        pq.add(new long[]{0,0});
        long[] ways=new long[n];
        ways[0]=1;
        while(!pq.isEmpty()){
            long[] curr=pq.poll();
            int node=(int)curr[0];
            long wt=curr[1];

            if(wt>dis[node]) continue;
            for(long[] x:adj.get(node)){
                int v=(int)x[0];
                long wt1=x[1];
                
                if(wt1+wt<dis[v]){
                    dis[v]=wt+wt1;
                    ways[v]=ways[node];
                    pq.add(new long[]{v,dis[v]});
                }
                else if(wt+wt1==dis[v]){
                    ways[v]=(ways[v]+ways[node])%1000000007;
                }
            }
        }
        return (int)ways[n-1];


    }
}
