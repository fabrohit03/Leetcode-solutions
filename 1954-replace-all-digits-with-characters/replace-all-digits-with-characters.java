class Solution {
    public String replaceDigits(String s) {
        String res ="";
        for(int i=0; i<s.length(); i++){
            if(i%2 !=0){
                char ch = (char)(s.charAt(i-1)+(s.charAt(i)-'0'));
                res += ch;
            }else{
                res +=s.charAt(i);
            }
        }
        return res;
    }
}