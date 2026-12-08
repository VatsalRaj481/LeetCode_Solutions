class Solution {
    public String minimizeResult(String expression) {
        int plus = expression.indexOf('+');
        long min = Long.MAX_VALUE;
        String ans = "";

        for(int i=0;i<plus;i++){
            for(int j=plus+1;j<expression.length();j++){
                long left = i==0 ? 1:Long.parseLong(expression.substring(0,i));
                long num1 = Long.parseLong(expression.substring(i,plus));
                long num2 = Long.parseLong(expression.substring(plus+1,j+1));
                long right = j==expression.length()-1 ? 1:Long.parseLong(expression.substring(j+1));
                long result = left*(num1+num2)*right;
                if(result<min){
                    min=result;
                    ans = expression.substring(0,i)+"("
                            +expression.substring(i,j+1)+")"
                            +expression.substring(j+1);
                }
            }
        }
        return ans;
    }
}