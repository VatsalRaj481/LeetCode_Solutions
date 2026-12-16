class Solution {
    public long numberOfPairs(int[] nums1, int[] nums2, int k) {
        int max=0,n=nums1.length,m=nums2.length;
        Map<Integer,Integer> freq1 = new HashMap<>();
        Map<Integer,Integer> freq2 = new HashMap<>();
        long count=0;
        for(int i=0;i<n;i++){
            freq1.put(nums1[i],freq1.getOrDefault(nums1[i],0)+1);
            max=Math.max(max,nums1[i]);
        }
        for(int i=0;i<m;i++){
            freq2.put(nums2[i],freq2.getOrDefault(nums2[i],0)+1);
        }
        for(int b:freq2.keySet()){
            long step = (long) b*k;
            for(long multiple=step;multiple<=max;multiple+=step){
                int freq = freq1.getOrDefault((int)multiple,0);
                count+=(long)freq*freq2.get(b);
            }
        }
        return count;
    }
}