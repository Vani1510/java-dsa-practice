class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        // Write your solution here
        int n=dungeon.length,m=dungeon[0].length;
        int []dp=new int[m+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[m-1]=1;
        for(int i=n-1;i>=0;i--){
          for(int j=m-1;j>=0;j--){
            dp[j]=Math.max(1,Math.min(dp[j],dp[j+1])-dungeon[i][j]);
          }
        }
        return dp[0];
    }
}