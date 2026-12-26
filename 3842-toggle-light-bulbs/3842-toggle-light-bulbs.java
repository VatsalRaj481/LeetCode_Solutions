class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[100];
        for(int bulb:bulbs){
            freq[bulb-1]++;
        }
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<freq.length;i++){
            if(freq[i]%2!=0){
                result.add(i+1);
            }
        }
        return result;
    }
}