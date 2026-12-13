class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] copy = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                copy[i][j] = matrix[i][j];
            }
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                 if(copy[i][j]==0){
                for(int k=0;k<matrix.length;k++){
               
                    
                    matrix[k][j]=0;
                }
                  for(int k=0;k<matrix[0].length;k++){
               
                    
                    matrix[i][k]=0;
                }

                }

            }
        }
    }
}