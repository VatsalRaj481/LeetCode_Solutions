class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> result = new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    if((i==0 || land[i-1][j]==0) && (j==0 || land[i][j-1]==0)){
                        int r=i;
                        int c=j;
                        while(c<n && land[i][c]==1)c++;
                        while(r<m && land[r][j]==1)r++;
                        result.add(new int[]{i,j,r-1,c-1});
                    }
                }
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}