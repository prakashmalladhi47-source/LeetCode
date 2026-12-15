class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int arr[] = new int[n-k+1];
        ArrayDeque<Integer> q = new ArrayDeque<>();
       // q.offerFirst(0);

        for(int i=0; i<n; i++){
            if(!q.isEmpty() && q.peekFirst() < i-k+1)
                q.pollFirst();
            while(!q.isEmpty() && nums[q.peekLast()] < nums[i]){
                q.pollLast();
            }
            q.offerLast(i);
            if(i >= k-1)
                arr[i-k+1] = nums[q.peekFirst()]; 
        }  
        return arr;
    }
}