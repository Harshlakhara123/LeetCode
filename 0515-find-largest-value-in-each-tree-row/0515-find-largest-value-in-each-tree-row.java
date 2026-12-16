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
    public List<Integer> largestValues(TreeNode root) {
        List<Integer>ans = new ArrayList<>();
        if(root == null)return ans;
        Queue<TreeNode>q = new LinkedList<>();
        q.offer(root);
        int mx = Integer.MIN_VALUE;
        while(!q.isEmpty()){
            int k = q.size();
            for(int i = 1 ; i <= k ; i++){
                TreeNode curr = q.poll();
                mx = Math.max(mx,curr.val);
                if(curr.left != null)q.offer(curr.left);
                if(curr.right != null)q.offer(curr.right);
            }
            ans.add(mx);
            mx = Integer.MIN_VALUE;
        }
        return ans;
    }
}