class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[][] dp= new int[n][m];
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans=Math.max(ans,dfs(matrix,-1,i,j,n,m,dp));
            }
        }
        return ans;
    }
    public int dfs(int[][] matrix,int prev,int i, int j,int n, int m,int[][] dp){
        if(i<0 || i>=n || j<0 || j>=m || matrix[i][j]<=prev){
            return 0;
        }
        if(dp[i][j]!=0) return dp[i][j];
        int a=Math.max(1+dfs(matrix,matrix[i][j],i+1,j,n,m,dp),1+dfs(matrix,matrix[i][j],i-1,j,n,m,dp));
        int b=Math.max(1+dfs(matrix,matrix[i][j],i,j+1,n,m,dp),1+dfs(matrix,matrix[i][j],i,j-1,n,m,dp));
        return dp[i][j]=Math.max(a,b);
        

    }
}