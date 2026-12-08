class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, minAverageDifference = Long.MAX_VALUE;
        int result=0;
        for (int num : nums) {
            total += num;
        }
        long first = 0;
        for (int i = 0; i < nums.length; i++) {
            first += nums[i];
            total -= nums[i];
            long firstAverage = first / (i + 1);
            long lastAverage = 0;
            if (i != nums.length - 1) {
                lastAverage = total / (nums.length - i - 1);
            }
            long absoluteDifference = Math.abs(firstAverage - lastAverage);
            if(absoluteDifference<minAverageDifference){
                minAverageDifference=absoluteDifference;
                result=i;
            }
        }
        return result;
    }
}