
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        int n = nums1.length;
        int m = nums2.length;

        int arr[] = new int[n];

        for(int i = 0; i < n; i++) {

            arr[i] = -1;

            for(int j = 0; j < m; j++) {

                if(nums1[i] == nums2[j]) {

                    for(int l = j+1; l < m; l++) {

                        if(nums2[l] > nums2[j]) {
                            arr[i] = nums2[l];
                            break;
                        }
                    }

                    break;
                }
            }
        }

        return arr;
    }
}
