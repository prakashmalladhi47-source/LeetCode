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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> al = new ArrayList<>();
        if(root == null) return al;
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode first = null;
        q.offer(root);
        while(!q.isEmpty()){
            int n = q.size();
            for(int i=0; i<n; i++){
                first = q.poll();
                  //al.add(first.val);
                if(first.left != null) q.offer(first.left);
                if(first.right != null) q.offer(first.right);
            }
           al.add(first.val);
        }
        return al;
    }
}