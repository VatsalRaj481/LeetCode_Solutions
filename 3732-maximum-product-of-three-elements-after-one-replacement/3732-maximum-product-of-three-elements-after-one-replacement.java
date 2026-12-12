class Solution {
    public long maxProduct(int[] nums) {
        int n1=0,n2=0;
        for(int num:nums){
            int n=Math.abs(num);
            if(n>n2){
                if(n>n1){
                    n2=n1;
                    n1=n;
                }
                else{
                    n2=n;
                }
            }
        }
        return (long)n1*n2*100000;
    }
}