class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        
        int left = 0;
        int n = nums.length, i = 0;
        Deque<Integer> queue = new ArrayDeque();

        int[] res = new int[n - k + 1];

        for(int right = 0; right < n; right++){

            while(!queue.isEmpty() && nums[queue.peekLast()] < nums[right]){
                queue.pollLast();
            }

            queue.addLast(right);

            if(queue.peekFirst() < left){
                queue.pollFirst();
            }

            if(right - left == k - 1){
                res[i++] = nums[queue.peekFirst()];
                left++;
            }
        }

        return res;
    }
}
