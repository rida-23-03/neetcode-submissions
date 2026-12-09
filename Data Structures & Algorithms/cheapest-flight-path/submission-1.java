class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] x:flights){
            adj.get(x[0]).add(new int[]{x[1],x[2]});
        }
        int[] dis=new int[n];
        Arrays.fill(dis,Integer.MAX_VALUE);
        dis[src]=0;
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{0,src,0});
        while(!q.isEmpty()){
            int s=q.size();
            for(int i=0;i<s;i++){
                int[] curr=q.poll();
                int flight=curr[0];
                int node=curr[1];
                int cost=curr[2];

                if(flight==k+1) continue;
                for(int[] x:adj.get(node)){
                    int v=x[0];
                    int newc=x[1];
                    int newf=flight+1;
                    if(cost+newc<dis[v]){
                        dis[v]=cost+newc;
                        q.add(new int[]{newf,v,dis[v]});
                    }
                }
            }
        }
        if(dis[dst]==Integer.MAX_VALUE) return -1;
        return dis[dst];

    }
}
