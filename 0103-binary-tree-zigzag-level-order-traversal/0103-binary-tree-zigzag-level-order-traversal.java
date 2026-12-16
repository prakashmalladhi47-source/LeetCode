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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Deque<TreeNode> dq = new ArrayDeque<>();
        List<List<Integer>> out = new ArrayList<>();
        if(root == null) return out;
        dq.offerFirst(root);
        int level = 1;

        while(!dq.isEmpty()){
            int n = dq.size();
            List<Integer> al = new ArrayList<>();

            for(int i=0; i<n; i++){
                if(level%2 != 0){
                    TreeNode curr = dq.pollFirst();
                    al.add(curr.val); 
                    if(curr.left != null) dq.offerLast(curr.left);
                    if(curr.right != null) dq.offerLast(curr.right);
                }
                else{
                    TreeNode curr = dq.pollLast();
                    al.add(curr.val); 
                    if(curr.right != null) dq.offerFirst(curr.right);
                    if(curr.left != null) dq.offerFirst(curr.left);
                }
            }
            out.add(al);
            level++;
        }
        return out;
    }
}