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



// // root diya h mtlb binary tree diya h ??intger k diya h , mtlb k k koi integer value h , 

// //  Q1 return kya krna h ? Q2 pehle index pr mtlb ,kisi node pr sari values ? node to ek rehti h?

// // solution
// // 1 sabse pehle tree ko traverse kr ke sare lement ko ek array m input dalo then 
// // 2 us array ko sort kro 
// // 3 then kth mtlb k-1th index ki value reurn krni h simple??

// // tree m traverse kese krtey h ??
// // helper function kyu ? loop ki jgh , recursion ke through traverse krney k liye ??



// class Solution {
//     public int kthSmallest(TreeNode root, int k) {
//         // int ArrayLisr<Integer>
//         // name ArrayList<Integer> = new ArrayList<>();
//         // name ArrayList<Integer>
//         // ArrayList<Integer> name;

//         ArrayList<Integer> name=new ArrayList<>();

//         // while(root==null&&root.left==null&&root.right==null){name.add(node);}
//         // trre m 2 raste not like linked list ek to recursion lage ga not while/loop

//         // name.add(node.val);//loop kint baar func k parameter root h not node
//         name.add(root,val);



        

//         // name.sort();
//         // name.sortArrayList();
//         // sortArrayList(name);
//         // ArrayList.sort(name);


//         // return name[k-1];
//         // return getAt[k-1];
//         // return ArrayListget(k-1);
//          return name.get(k-1);
    
//         // return k;
        
//     }
//     //traverse krne k liye function vo node p jaye uske left uske right m value check kre fir kuch parameter return kre , ya vodi kyu ki traveerse function h BST ka , but hme values ko array /ArrayList m dalne ke liye traversal ke sath values bhi deni hongi  ,leftVal rightVal do value ddega fir function ke andar hi function ka call hoga jismey. vo function ko call kre ga jismey 


//     // public void travesalFunc(TreeNode root, TreeNode left,TreeNode right){
//     public void travesalFuncplusStore(TreeNode root,ArrayList<>() name){
//         // root.val=val;
//         // root.left.val=leftVal;
//         // root.right.val=rightVal;
//         if root.val==null return;  //void function ko band krna 
//         name.add(root.val); //index ka dikat nhi h ? jese arrray m index define krna rehta tha i ??

//         traversalFuncplusStore(root.left);
//         traversalFuncplusStore(root.right);
//     }
// }


// // kth smallest element return krna h ??
// // array vs ArrayList m difference ?
// // ArrayList ko parameter mein pass karo ArrayList ko parameter ki list m bjo kyu??



// 1sabse pehle Bst ko ek array m /ArrayList m store karao 
// 2fir return kar do sort kr k reture(ArrayListName[k-1])

// 1 k liye recurive function bana pade ga jo recursion ke through ArrayList m store kra sake 





//Collection.sort(name of AL) se kth smallest element , brute force : O(NlogN) time complexity

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        //arraylist ko define kro create kr 
        // AL<type> name= new AL<>();   new AL<>() bakchodi smjh nhi aati kyu krte h 

        ArrayList<Integer> nameAL=new ArrayList<>();
        reTravStoFunN(root,nameAL);

        Collections.sort(nameAL);
         
        // return nameAL[k-1]; 
        return nameAL.get(k-1);

        
    }
    // recursive traversal and stor function to store in arraylist 

    public void reTravStoFunN(TreeNode root,ArrayList<Integer>nameAL){
        if(root==null){return;}//close recursive func 
        nameAL.add(root.val);

        reTravStoFunN(root.left,nameAL);
        reTravStoFunN(root.right,nameAL);
    

    }
}
 


// // without collections.sort(nameodAL)  O(n) time complexity
// class Solution {
//     public int kthSmallest(TreeNode root, int k) {
//         //arraylist ko define kro create kr 
//         // AL<type> name= new AL<>();   new AL<>() bakchodi smjh nhi aati kyu krte h 

//         ArrayList<Integer> nameAL=new ArrayList<>();
//         reTravStoFunN(root,nameAL);

//         //Collections.sort(nameAL);
         
//         // return nameAL[k-1]; 
//         return nameAL.get(k-1);

        
//     }
//     // recursive traversal and stor function to store in arraylist 

//     public void reTravStoFunN(TreeNode root,ArrayList<Integer>nameAL){
//         if(root==null){return;}//close recursive func 
        

//         reTravStoFunN(root.left,nameAL);
//         nameAL.add(root.val);
//         reTravStoFunN(root.right,nameAL);
    

//     }
// }

