
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        char[] arr = hamsters.toCharArray();
        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                if ((i > 0 && arr[i-1] == 'B') ||
                    (i < n-1 && arr[i+1] == 'B')) {
                    continue;
                }
                if (i+1 < n && arr[i+1] == '.') {
                    count++;
                    arr[i+1] = 'B';
                }
                else if (i > 0 && arr[i-1] == '.') {
                    count++;
                    arr[i-1] = 'B';
                }
                else {
                    return -1;
                }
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