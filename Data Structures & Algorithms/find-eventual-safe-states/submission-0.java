class Solution {
    public int[] eventualSafeNodes(int[][] graph) {
        int n=graph.length;
        ArrayList<ArrayList<Integer>> rev=new ArrayList<>();
        for(int i=0;i<n;i++){
            rev.add(new ArrayList<>());
        }
        int[] outdeg=new int[n];
        for(int i=0;i<n;i++){
            for(int x:graph[i]){
                outdeg[i]++;
                rev.get(x).add(i);
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(outdeg[i]==0){
                q.add(i);
            }
        }
        List<Integer> ans=new ArrayList<>();

        while(!q.isEmpty()){
            int node=q.poll();
            ans.add(node);
            for(int x:rev.get(node)){
                outdeg[x]--;
                if(outdeg[x]==0){
                    q.add(x);
                }
            }
        }
        Collections.sort(ans);
        int[] res=new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            res[i]=ans.get(i);
        }
        return res;
    }
}
