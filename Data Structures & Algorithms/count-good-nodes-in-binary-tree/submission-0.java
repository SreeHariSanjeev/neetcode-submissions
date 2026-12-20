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
    public int goodNodes(TreeNode root) {
        if(root == null)
        {
            return 0;
        }
        return dfs(root.left, root.val ) + dfs(root.right, root.val) + 1;
    }
    int dfs(TreeNode root, int maxSeen)
    {
        if(root == null)
            return 0;
        int count = 0;
        if(root.val >= maxSeen)
        {
            maxSeen = root.val;
            count = 1;
        }
        return count + dfs(root.left, maxSeen) + dfs(root.right, maxSeen);
    }
}
