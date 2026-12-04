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
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        res.clear();
        List<Integer> list=new ArrayList<>();
        findPath(root,0,targetSum,list);
        return res;
    }
    public void findPath(TreeNode root, int sum, int targetSum, List<Integer> list){
        if(root==null){
            return;
        }
        sum=sum+root.val;
        list.add(root.val);
        if(root.left==null && root.right==null){
            if(sum==targetSum){
                res.add(new ArrayList<>(list));
            }
            list.remove(list.size()-1);
            return;
        }
        findPath(root.left,sum,targetSum,list);
        findPath(root.right,sum,targetSum,list);
        list.remove(list.size()-1);
    }
}