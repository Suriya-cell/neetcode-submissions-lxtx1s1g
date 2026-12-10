class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int n = piles.length;
        int maxx = 0;

        for(int num : piles){
            maxx = Math.max(maxx, num);
        }

        int left = 1;
        int right = maxx;

        while(left <= right){

            int mid = left + (right - left) / 2;

            long speed = 0;

            for(int num : piles){
                speed += num / mid + (num % mid == 0 ? 0 : 1);
                // speed += (ele + mid - 1) / mid;
                // speed += (ele - 1) / mid + 1;
            }

            if(speed <= h){
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }

        return left;
    }
}