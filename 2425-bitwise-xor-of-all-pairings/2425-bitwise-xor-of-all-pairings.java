// class Solution {
//     public int xorAllNums(int[] nums1, int[] nums2) {
//         int sum = 0, result = 0;
//         for (int i = 0; i < nums2.length; i++) {
//             for (int j = 0; j < nums1.length; j++) {
//                 sum ^= nums2[i] ^ nums1[j];
//             }
//         }
//         return sum;
//     }
// }

class Solution {
    public int xorAllNums(int[] nums1, int[] nums2) {
        int result = 0;

        if (nums2.length % 2 == 1) {
            for (int num : nums1) {
                result ^= num;
            }
        }

        if (nums1.length % 2 == 1) {
            for (int num : nums2) {
                result ^= num;
            }
        }

        return result;
    }
}