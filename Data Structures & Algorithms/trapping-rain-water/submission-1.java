class Solution {
    public int trap(int[] h) {
        int left = 0;
        int right = h.length - 1;
        int maxLeft = Integer.MIN_VALUE;
        int maxRight = Integer.MIN_VALUE;
        int blocks = 0;

        while(left < right){
            if(h[left] < h[right]){
                if(h[left] < maxLeft){
                    blocks += maxLeft - h[left];
                }
                else{
                    maxLeft = h[left];
                    blocks += maxLeft - h[left];
                }
                left++;
            }
            else{
                if(h[right] < maxRight){
                    blocks += maxRight - h[right];
                }
                else{
                    maxRight = h[right];
                    blocks += maxRight - h[right];
                }
                right--;
            }
        }
        return blocks;

    }
}
