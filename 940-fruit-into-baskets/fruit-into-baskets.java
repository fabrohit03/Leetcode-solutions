class Solution {
    public int totalFruit(int[] fruits) {
        int res = -1;
        int low = 0;
        int n = fruits.length;
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int high =0; high <n; high++){
            int ch = fruits[high];
            map.put(ch,map.getOrDefault(ch,0)+1);
            while(map.size()>2){
                int lc = fruits[low];
                map.put(lc,map.getOrDefault(lc,0)-1);
                if(map.get(lc)==0){
                    map.remove(lc);
                }
                low++;
            }
            if(map.size() <=2){
                res = Math.max(res,high-low+1);
            }
        }
        return res;
    }
}