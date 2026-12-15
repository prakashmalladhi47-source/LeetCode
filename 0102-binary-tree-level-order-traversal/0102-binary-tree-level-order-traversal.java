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
//class Solution {
//    public List<List<Integer>> levelOrder(TreeNode root) {
//        List<Integer> al = new ArrayList<>();
//        Queue<TreeNode> q = new LinkedList<>();
//        q.offer(root);
//        while(!q.isEmpty()){
//            TreeNode first = q.poll();
//            al.add(first.val);
//        if(first.left != null) q.offer(first.left);
//        if(first.right != null) q.offer(first.right);
//        }
//        return al;
//    }
//}


class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        if(root == null) return ans;

        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);

        while(!q.isEmpty()) {

            int size = q.size();

            List<Integer> al = new ArrayList<>();

            for(int i = 0; i < size; i++) {

                TreeNode first = q.poll();

                al.add(first.val);

                if(first.left != null)
                    q.offer(first.left);

                if(first.right != null)
                    q.offer(first.right);
            }

            ans.add(al);
        }

        return ans;
    }
}
