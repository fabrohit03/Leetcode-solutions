class Solution {
    public int lengthOfLongestSubstring(String s) {
      int low = 0;
      int n = s.length();
      int res = 0;
      HashMap<Character,Integer>map = new HashMap<>();
      for(int i=0; i<n; i++){
        char ch = s.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
        while(map.get(ch)>1){
            char lc = s.charAt(low);
            map.put(lc,map.get(lc)-1);
            if(map.get(lc)==0){
                map.remove(lc);
            }
            low++;
        }
        res = Math.max(res,i-low+1);
      }
      return res;
    }
}