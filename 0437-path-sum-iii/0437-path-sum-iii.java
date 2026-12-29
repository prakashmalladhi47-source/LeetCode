/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    int count = 0;

    public int pathSum(TreeNode root, int targetSum) {
        long sum = 0L;
        Map<Long,Integer> map = new HashMap<>();
        map.put(sum, 1);

        dfs(root, sum, targetSum, map);

        return count;
    }

    public void dfs(TreeNode root, long sum, int targetSum, Map<Long, Integer> map){
        if(root == null)
            return;
        
        sum += root.val;
        count += map.getOrDefault(sum - targetSum, 0);
        map.put(sum, map.getOrDefault(sum, 0) + 1);

        dfs(root.left, sum, targetSum, map);
        dfs(root.right, sum, targetSum, map);

        map.put(sum, map.get(sum) - 1);
    }
}