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
    public int minimumOperations(TreeNode root) {
        int total=0;
        Queue<TreeNode> queue=new LinkedList();
        queue.add(root);
        while(!queue.isEmpty()){
            int n=queue.size();
            int sorted[]=new int[n];
            int arr[]=new int[n];
            Map<Integer,Integer> map=new HashMap<>();
            for(int i=0;i<n;i+=1){
                TreeNode curr=queue.poll();
                arr[i]=curr.val;
                sorted[i]=curr.val;
                map.put(arr[i],i);
                if(curr.left!=null)
                queue.add(curr.left);
                if(curr.right!=null)
                queue.add(curr.right);
            }
            Arrays.sort(sorted);
            int count=0;
            for(int i=0;i<n;i+=1){
                if(sorted[i]!=arr[i]){
                    count+=1;
                    int index=map.get(sorted[i]);
                    int temp=arr[i];
                    arr[i]=arr[index];
                    arr[index]=temp;
                    map.put(arr[i],index);
                    map.put(arr[index],index);
                }
            }
            total+=count;
        }
            return total; 
    }

}