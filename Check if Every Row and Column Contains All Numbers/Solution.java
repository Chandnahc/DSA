class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        if(n==1) return matrix[0][0]==1;
        // int sum = n*(n+1)/2;
        for(int i=0;i<n;i++){
            Set<Integer> row = new HashSet<Integer>();
            Set<Integer> col = new HashSet<Integer>();
            for(int j=0;j<n;j++){
                row.add(matrix[i][j]);
                col.add(matrix[j][i]);
            }
            if(row.size()!=n || col.size()!=n) return false;
        }
        return matrix[0][0]!=matrix[0][1];
    }
}