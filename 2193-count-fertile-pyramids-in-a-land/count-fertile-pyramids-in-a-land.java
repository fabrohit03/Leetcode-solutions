class Solution {
    int countPy(int[][]grid){
        int res=0;
        int rows=grid.length;
        int cols=grid[0].length;
        for(int i=1; i<rows; i++){
            for(int j=1; j<cols-1; j++){
                if(grid[i][j]==1 && grid[i-1][j-1] > 0 && grid[i-1][j]>0 && grid[i-1][j+1] > 0){
                    grid[i][j]=Math.min(grid[i-1][j-1],grid[i-1][j+1])+1;
                    res += grid[i][j]-1;
                }
            }
        }
        return res;
    }
    public int countPyramids(int[][] grid) {
        int rows= grid.length;
        int cols = grid[0].length;
        int[][]copy = new int[rows][cols];
        for(int i=0; i<rows; i++){
            copy[i]=grid[i].clone();
        }
        int ans = countPy(copy);
        int[][]reverse = new int[rows][cols];
        for(int i=0; i<rows; i++){
            reverse[i]=grid[rows-1-i].clone();
        }
        ans +=countPy(reverse);
        return ans;
    }
}