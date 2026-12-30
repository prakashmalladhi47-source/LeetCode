class Solution {
    public int[] countBits(int n) {
        int arr[] = new int[n+1];

        // for(int i=0; i<=n; i++){
        //     int num = i;
        //     int count = 0;
        //     while(num > 0){
        //         count += 1;
        //         num = num & (num - 1);
        //     }
        //     arr[i] = count;
        // }
        // return arr;

        
        for(int i = 0; i <= n; i++) {
            arr[i] = arr[i / 2] + (i % 2);
        }
        return arr;
    }
}