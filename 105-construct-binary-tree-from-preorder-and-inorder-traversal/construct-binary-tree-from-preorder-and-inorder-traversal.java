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
    int index=0;
    HashMap<Integer,Integer> map=new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return createTree(preorder,0,inorder.length-1);
    }
    public TreeNode createTree(int[] preorder,int low,int high) {
        if (low>high){
            return null;
        }
        TreeNode root=new TreeNode(preorder[index]);
        index++;
        int id=map.get(root.val);
        root.left=createTree(preorder,low,id-1);
        root.right=createTree(preorder,id+1,high);
        return root;
    }
}