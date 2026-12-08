class Solution {
    public int countMonobit(int n) {
        int num=1,count=1;
        while(num<=n){
            num=2*num+1;
            count++;
        }
        return count;
    }
}


// class Solution {
//     public int countMonobit(int n) {
//         int count=0;
//         for(int i=0;i<=n;i++){
//             if(isMonoBit(i)){
//                 count++;
//             }
//         }
//         return count;
//     }
//     private boolean isMonoBit(int n){
//         int bit=n&1;
//         while(n>0){
//             if((n&1)!=bit){
//                 return false;
//             }
//             n>>=1;
//         }
//         return true;
//     }
// }