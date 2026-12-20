// /**
//  * Definition for a binary tree node.
//  * public class TreeNode {
//  *     int val;
//  *     TreeNode left;
//  *     TreeNode right;
//  *     TreeNode() {}
//  *     TreeNode(int val) { this.val = val; }
//  *     TreeNode(int val, TreeNode left, TreeNode right) {
//  *         this.val = val;
//  *         this.left = left;
//  *         this.right = right;
//  *     }
//  * }
//  */
// //   logic ye hona chaiye ki 
// //  agar BST ka rule (left m node se chota aur right m bada ) nhi h to BST nhi
// class Solution {
//     public boolean isValidBST(TreeNode root) {
//         return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
        
//     }
//     private boolean validate(TreeNode node, long min, long max){
//         if(node==null) return true;

//         if(node.val<=min||node.val>=max){
//             return false;
//         }

//         return validate(node.left, min, node.val)&&validate(node.right,node.val,max);
//     }
// }



// immediate child nhi ,purey ke liye check krna rhey (pura left pura right)



// helperfunchtion
class Solution {
    public
     boolean helperfun(TreeNode root ,TreeNode min, TreeNode max){
        if(root==null){return true;}

        if(min!=null&& root.val<=min.val){return false;}
        if(max!=null&&root.val>=max.val){return false;}


        
        //recursion :recursive call

        return(helperfun(root.left,min,root)&& helperfun(root.right,root,max));

    }
    public boolean isValidBST(TreeNode root) {
        return helperfun(root,null, null);
        
    }
}