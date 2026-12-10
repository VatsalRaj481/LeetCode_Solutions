class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] operation:operations){
            int oldValue = operation[0];
            int newValue = operation[1];
            int idx = map.get(oldValue);
            nums[idx]=newValue;
            map.remove(oldValue);
            map.put(newValue,idx);
        }
        return nums;
    }
}