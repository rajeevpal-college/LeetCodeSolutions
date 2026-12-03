// power of 2 mtlb repeated division kro 2 se hr bar zero aaya to return true else false

// condition for zero and negative check kro
class Solution {
    public boolean isPowerOfTwo(int n) {
        int num =n;
        int count =0;
        if(n<=0) return false ;
        else {
        while (num>0){
            if (num%2!=0){count++;}
            num=num/2;

        }
        if(count>1){return false;}
        else return true;
        }
    }
    // n     16 8 4 2 0
    // n%2.   0 0 0 0 2
    // count  0 0 0 0 1
}