class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int lastBucket = -2;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H') {
                continue;
            }
            if (lastBucket == i - 1) {
                continue;
            }
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                lastBucket = i + 1;
                count++;
            }
            else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                lastBucket = i - 1;
                count++;
            }
            else {
                return -1;
            }
        }
        return count;
    }
}

// class Solution {
//     public int minimumBuckets(String hamsters) {
//         int n = hamsters.length(),count=0;
//         StringBuilder sb = new StringBuilder(hamsters);
//         for(int i=0;i<n;i++){
//             if(sb.charAt(i)=='H'){
//                 if((i>0 && sb.charAt(i-1)=='B') || (i<n-1 && sb.charAt(i+1)=='B')){
//                     continue;
//                 }
//                 else if(i<n-1 && sb.charAt(i+1)=='.'){
//                     sb.setCharAt(i+1,'B');
//                     count++;
//                 }
//                 else if(i>0 && sb.charAt(i-1)=='.'){
//                     sb.setCharAt(i-1,'B');
//                     count++;
//                 }
//                 else{
//                     return -1;
//                 }

//             }
//         }
//         return count;
//     }
// }