class Solution {
    public int[] decrypt(int[] code, int k) {
        int [] res = new int[code.length];
        int n = code.length;
        if(k==0) return res;
        int sum = 0;
        int start = 1;
        int end = k;
        if(k<0){
            start = n+k;
            end = n-1;
        }
        for(int i=start; i<=end; i++){
            sum += code[i];
        }
        for(int i=0; i<n; i++){
            res[i]=sum;
            sum -= code[start%n];
            sum += code[(end+1)%n];
            start++;
            end++;
        }
        return res;
    }
}