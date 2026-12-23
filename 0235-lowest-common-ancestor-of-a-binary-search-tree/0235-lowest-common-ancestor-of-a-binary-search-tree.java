// /**
//  * Definition for a binary tree node.
//  * public class TreeNode {
//  *     int val;
//  *     TreeNode left;
//  *     TreeNode right;
//  *     TreeNode(int x) { val = x; }
//  * }
//  */

// // kya keh rha h ?LCA??
// // descedant ?? bacchaeeee?? anscistors mtlb bhudddde??

// // T kya h ?? p q kya h ??,  
// // p aur q do ancestor node h 
// // T ke descendant h p and q 


// // mtlb do p and q root /node diye hongey  hmey batana h un dono ka sabse pehla common ancestor (upper / bada node /unse bada node ) kon h 

// // algorithm?
// // hame na nichey se upar ki  taraf traverse krna ho 
// // 1st pse upar 
// // 2nd q se upar 
// // jab p se upar ==q se upar to kisi ek ko return krwa

// // code //intution 
// // recursive function banao jo nichey se upar ki taraf jaye ga 
// // jese root.left root.right hota h wese hi upar jane ke liye kya syntax 
// // left.root?? right.root?? 
// // ya fir upar se hi traverse kre ga jab q aur kyu mil jaye ge 
// // 3ra. ya fir hr root/root k left /root k right se traverse kre ge aur agar p aur q aa gaya  to vo ancestor hoga , , 
// // ese sare ancestor ki list bana lo. jo sabse chota hua usko return and vhi LCA hoga. ?  ya fir krtey jao jo last wala root hoga jise p aur q dono mil jaye vo hoga LCA

//  //parameter kya lenge ??nkitne lenge ?? aur in parameter ke name jaruri h kuch specfific ho upar wale se matche dho ya randomly kuch bhi rakh saktye h?

//     // ancetor function ka return void nhi Treenode hoga ??

// class Solution {
    

   
//     // public TreeNode ancestor (TreeNode root ){

//     public TreeNode ancestor (TreeNode root,TreeNode p ,TreeNode q ){

//    //if else k liye bhi return hoga 
//     if(p.val < root.val&&q.val < root.val){//root=root.left; //recursive call 
//     return ancestor(root.left, p, q); }

//     else if(p.val > root.val&&q.val > root.val){ //root=root.right;
//     return ancestor(root.right,p,q); 
//      }

//    // ya fir direct else kr do // else {return root;}
//     // else if (p.val>root.val&&q.val<root.val||p.val<root.val&&q.val>root.val){return root;}
//     else return root; 
    
//     }



//     public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//         // return ke liye braces nhi rehtey h na
//         return ancestor(root,p,q);
        
//     }

//     // return ancestor(root,p,q);




// }

// // recursive function banao usmey 3 cases chech kro 
// // c1. dono p aur q chote h root se
// // c2. dono p aur q bade h root se 
// // c3 pbada h q chota h root se ya fir p chota h aur q bada h // mtlb ek bada h aur ek chota h value se 




// method 2 iterative approach 

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {


        while(root!=null){
        if (p.val<root.val&&q.val<root.val){root=root.left;}
        else if(p.val>root.val&&q.val>root.val){root=root.right;}
        else return root;}
       
    return null;
    
    }
    // java compiler ko khus krney k liye ke farji null return outside loop and function ??
    // return null;
    
}

//agar ye bst nhi hota normal binary tree hota ton

// dono alag side of root mile ge to vo hi LCA


