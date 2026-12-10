class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        
        int row = mat.length;
        int col = mat[0].length;

        int left = 0;
        int right = row * col - 1;

        while(left <= right){

            int mid = left + (right - left) /2;
            int r = mid / col, c = mid % col;

            if(target == mat[r][c]){
                return true;
            }
            else if(target > mat[r][c]){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }
        return false;
    }
}
