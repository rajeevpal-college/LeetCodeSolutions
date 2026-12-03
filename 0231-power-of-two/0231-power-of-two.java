// // power of 2 mtlb repeated division kro 2 se hr bar zero aaya to return true else false

// // O(1) TC m solve kro-bit manipulation 

// // condition for zero and negative check kro

// eturn (n&(n-1)==0)&&n>0; why bad oper error

// class Solution {
//     public boolean isPowerOfTwo(int n) {
//         int num =n;
//         int count =0;
//         if(n<=0) return false ;
//         else {
//         while (num>0){
//             if (num%2!=0){count++;}
//             num=num/2;

//         }
//         if(count>1){return false;}
//         else return true;
//         }
//     }
//     // n     16 8 4 2 0
//     // n%2.   0 0 0 0 2
//     // count  0 0 0 0 1
// }


// class Solution {
//     public boolean isPowerOfTwo(int n) {
//         if(n>0&&(n & (n-1))==0)return true ;
//         else return false ;
        
//     }
// }


// class Solution {
//     public boolean isPowerOfTwo(int n) {
//        return ((n&(n-1))==0)&&n>0;
        
//     }
// }


class Solution {
    public boolean isPowerOfTwo(int n) {
       return Integer.bitCount(n)==1&&n>0;
        
    }
}





// can be done by bit manipulation: n&(n-1)
// 8 1000
// 7 0111

// 8(bitwise and single )&7==0

// in java lagest power of 2 that can fit in 32 bit is 2^30

