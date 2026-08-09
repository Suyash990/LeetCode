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
    int maxLev=0; 
    int sum=0; 
    public int deepestLeavesSum(TreeNode root) {
        if(root==null) return 0;
        SumAtLevel(root,0);
        return sum;
        }
    public void SumAtLevel(TreeNode root,int lev){
        if(root ==null) return;
        if(lev>maxLev){
            sum=0;maxLev=lev;
        }
        if(lev==maxLev){
            sum+=root.val;
        }
        SumAtLevel(root.left,lev+1);
        SumAtLevel(root.right,lev+1);
    }
}