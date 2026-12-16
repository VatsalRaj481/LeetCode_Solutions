class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if(n==1)return 1;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0]=1;
        right[n-1]=1;
        int max = left[0];
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]){
                left[i]=left[i-1]+1;
            }
            else{
                left[i]=1;
            }
            max = Math.max(max,left[i]);
        }
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                right[i]=right[i+1]+1;
            }
            else{
                right[i]=1;
            }
        }
        max = Math.max(1+right[1],max);
        max = Math.max(1+left[n-2],max);
        for(int i=1;i<n-1;i++){
            max=Math.max(max,left[i-1]+1);
            max=Math.max(max,right[i+1]+1);
            if(nums[i-1]<=nums[i+1]){
                max=Math.max(max,left[i-1]+right[i+1]+1);
            }
        }
        return max;
    }
}