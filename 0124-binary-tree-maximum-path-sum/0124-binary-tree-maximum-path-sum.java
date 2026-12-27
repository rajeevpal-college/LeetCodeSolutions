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
//  */
//  path?? each pair of adjacent node in sequence has an edge connecting them
//  maximum path sum >sum of node values in bath > path node having common edges
class Solution {
    private int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root){
        dfs(root);
        return maxSum;
    }
    // public int maxPathSum(TreeNode root) {
    //     if(node==null){
    //         return 0;
    //     }



    public int dfs(TreeNode node){
        if(node==null){
            return 0;
        }
    

        int leftMax =Math.max(0,dfs(node.left));
        int rightMax=Math.max(0,dfs(node.right));


        int currentPath =node.val+leftMax+rightMax;
        maxSum=Math.max(maxSum,currentPath);

        return node.val+Math.max(leftMax,rightMax);        
    }
}