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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> al = new ArrayList<>();
        if(root == null) return al;
        Stack<TreeNode> st = new Stack<>();
        TreeNode curr = root;
        while( curr != null || !st.empty()){
            while(curr != null){
                st.push(curr);
                curr = curr.left;
            }
                al.add(st.peek().val);
                curr = st.peek().right;
                st.pop();
        }
        return al;
    }
}