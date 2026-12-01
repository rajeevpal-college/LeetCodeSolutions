// loop laga ke sare divisors. nikalo 
// fir sum kr k if condition ==num retur true
// m2 ek array bna saktey h divisors ki ya fir 
class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum=0,tem=num;

        for (int i=1;i<num;i++){
            if(num%i==0){sum=sum+i;}
        }
        if (sum==num) return true;
        else return false;
        
    }
}