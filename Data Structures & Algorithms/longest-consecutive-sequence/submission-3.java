class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        int maxlen=0;
        HashSet<Integer> set=new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        for(int i=0;i<n;i++){
            if(!(set.contains(nums[i]-1))){
                int curr=nums[i];
                int cnt=1;
                while(set.contains(curr+1)){
                    curr++;
                    cnt++;
                }
            maxlen=Math.max(maxlen,cnt);
            }

        }
        return maxlen;
    }
}