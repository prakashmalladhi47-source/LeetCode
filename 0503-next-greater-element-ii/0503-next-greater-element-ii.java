class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int arr[] = new int[n];
        Arrays.fill(arr,-1);
        for(int i=0; i<n; i++){
            int flag = -1;
            for(int j=i+1; j<n; j++){
                if(nums[i] < nums[j]){
                    arr[i] = nums[j];
                    flag = 0;
                    break; 
                }
            }
            if(flag == 0) continue;
            for(int j=0; j<i; j++){
                if(nums[i] < nums[j]){
                    arr[i] = nums[j];
                    break;
                }
            }
        }
        return arr;
    }
}