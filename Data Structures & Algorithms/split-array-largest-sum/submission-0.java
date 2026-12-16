class Solution {
    public int f(int[] nums,int mid){
        int c=1;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum>mid){
                c++;
                sum=nums[i];
            }
        }
        return c;
    }
    public int splitArray(int[] nums, int k) {
        int sum=0;
        int maxi=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            maxi=Math.max(maxi,nums[i]);
        }
        int low=maxi;
        int high=sum;
        while(low<=high){
            int mid=low+(high-low)/2;
            int splits=f(nums,mid);
            if(splits>k){
                low=mid+1;
            }
            else high=mid-1;
        }
        return low;
    }
}