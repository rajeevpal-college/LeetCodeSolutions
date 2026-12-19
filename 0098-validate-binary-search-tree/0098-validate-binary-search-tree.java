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
//   logic ye hona chaiye ki 
//  agar BST ka rule (left m node se chota aur right m bada ) nhi h to BST nhi
class Solution {
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
        
    }
    private boolean validate(TreeNode node, long min, long max){
        if(node==null) return true;

        if(node.val<=min||node.val>=max){
            return false;
        }

        return validate(node.left, min, node.val)&&validate(node.right,node.val,max);
    }
}
// immediate child nhi ,purey ke liye check krna rhey (pura left pura right)