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
    Stack<TreeNode> asc=new Stack<>();
    Stack<TreeNode> desc=new Stack<>();
    //Next Smallest Element
    public TreeNode getSmall(){
        if(asc.isEmpty()){
            return null;
        }
        TreeNode small=asc.peek();
        asc.pop();
        TreeNode rightChild=small.right;
        while(rightChild!=null){
            asc.push(rightChild);
            rightChild=rightChild.left;
        }
        return small;
    }
    //Next Largest Element
    public TreeNode getBig(){
        if(desc.isEmpty()){
            return null;
        }
        TreeNode big=desc.peek();
        desc.pop();
        TreeNode leftChild=big.left;
        while(leftChild!=null){
            desc.push(leftChild);
            leftChild=leftChild.right;
        }
        return big;
    }
    public boolean findTarget(TreeNode root, int k) {
        if(root==null){
            return false;
        }
        TreeNode t=root;
        //Intialize ascending stack
        while(t!=null){
            asc.push(t);
            t=t.left;
        }
        t=root;
        while(t!=null){
            desc.push(t);
            t=t.right;
        }
        //Intialize descending Stack
        TreeNode i=getSmall();
        TreeNode j=getBig();
        //Two Pointer Approach
        while(i!=null && j!=null && i.val<j.val){
            int sum=i.val+j.val;
            if(sum==k){
                return true;
            }
            else if(sum<k){
                i=getSmall();
            }
            else{
                j=getBig();
            }
        }
        return false;
    }
}