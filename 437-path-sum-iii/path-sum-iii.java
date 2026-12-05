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
    int count=0;
    public int pathSum(TreeNode root, int targetSum) {
        checkPath(root, targetSum);
        return count;
    }
    public void checkPath(TreeNode root, long targetSum) {
        if(root==null){
            return;
        }
        findPath(root,0L,targetSum);
        checkPath(root.left,targetSum);
        checkPath(root.right,targetSum);
    }
    public void findPath(TreeNode root, long sum, long targetSum){
        if(root==null){
            return;
        }
        sum=sum+root.val;
        if(sum==targetSum){
            count++;
        }
        findPath(root.left,sum,targetSum);
        findPath(root.right,sum,targetSum);
    }
}