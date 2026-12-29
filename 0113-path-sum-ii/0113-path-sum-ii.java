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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        dfs(root, 0, targetSum, curr, result);

        return result;
    }

    public void dfs(TreeNode root, int sum, int targetSum, List<Integer> curr, List<List<Integer>> result){
       if(root == null)  return;

        sum += root.val;
        curr.add(root.val);

        if(root.left == null && root.right == null && sum == targetSum){
            result.add(new ArrayList<Integer>(curr));
        }

        dfs(root.left, sum, targetSum, curr, result);
        dfs(root.right, sum, targetSum, curr, result);

        curr.remove(curr.size() - 1);
    }
}