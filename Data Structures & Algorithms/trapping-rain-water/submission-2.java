class Solution {
    public int trap(int[] h) {
        int left = 0;
        int right = h.length - 1;
        int maxLeft = Integer.MIN_VALUE;
        int maxRight = Integer.MIN_VALUE;
        int blocks = 0;

        while(left < right){
            if(h[left] < h[right]){
                if(h[left] > maxLeft){
                    maxLeft = h[left];
                }
                blocks += maxLeft - h[left];
                left++;
            }
            else{
                if(h[right] > maxRight){
                    maxRight = h[right];
                }
                blocks += maxRight - h[right];
                right--;
            }
        }
        return blocks;

    }
}
