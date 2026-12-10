class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;
        if(target < matrix[0][0]) return false;
        for(int i=0; i<row; i++){
            if(target > matrix[i][col-1]) continue;
            else{
                int left = 0;
                int right = col-1;
                if(target < matrix[i][0]) return false;
                while(left<=right){
                    int mid=left+(right-left)/2;
                    if(matrix[i][mid]==target) return true;
                    else if(matrix[i][mid] < target) left = mid+1;
                    else right = mid-1;
                }
                return false;
            }
        }
        return false;
    }
}
