import java.util.*;

class Solution {
    private static class Pair {
        TreeNode node;
        long index;

        Pair(TreeNode node, long index) {
            this.node = node;
            this.index = index;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(root, 0L));
        int maxWidth = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            long levelStartIndex = queue.peek().index;
            long first = 0;
            long last = 0;

            for (int i = 0; i < size; i++) {
                Pair current = queue.poll();
                TreeNode node = current.node;
                // Normalize index relative to the first node of this level
                long normIndex = current.index - levelStartIndex;

                if (i == 0) {
                    first = normIndex;
                }
                if (i == size - 1) {
                    last = normIndex;
                }

                if (node.left != null) {
                    queue.offer(new Pair(node.left, 2 * normIndex + 1));
                }
                if (node.right != null) {
                    queue.offer(new Pair(node.right, 2 * normIndex + 2));
                }
            }

            int width = (int) (last - first + 1);
            maxWidth = Math.max(maxWidth, width);
        }

        return maxWidth;
    }
}