class Solution {
    public int[] sortedSquares(int[] nums) {
       int i=0;
       int j=nums.length-1;
       int ind=nums.length-1;
       int[] res = new int[nums.length];
       while(i<=j){
        int lsq=nums[i]*nums[i];
        int rsq=nums[j]*nums[j];
        if(lsq>rsq){
            res[ind--]=lsq;
            i++;
        }else{
            res[ind--]=rsq;
            j--;
        }
       }
       return res;
    }
}