//loop lagaao left se right taq 
//ndigits nikalo number ki fir unka modular lo agar sari digits ka modulo 
//ek array kese return kre g 

// class Solution {
//     public List<Integer> selfDividingNumbers(int left, int right) {
//         int dig,num;
//         int returnA[];
//         int j=0;
//         for (int i=left;i<right ;i++){
//             while(i>0){
//             num=i;
//             dig=i%10;
//             i=i/10;
//             if(num%dig!=0){break;}
//             else returnA[j]=num;
//             }
//             j++;
 
//         }
//         return returnA[];
        
//     }
// }
class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> result = new ArrayList<>();

        for (int i = left; i <= right; i++) {
            int temp = i;
            boolean isSelfDividing = true;

            while (temp > 0) {
                int dig = temp % 10;
                // Agar digit 0 hai ya divide nahi karta, toh valid nahi hai
                if (dig == 0 || i % dig != 0) {
                    isSelfDividing = false;
                    break;
                }
                temp = temp / 10;
            }

            // Sari digits pass ho gayi toh list mein add kar do
            if (isSelfDividing) {
                result.add(i);
            }
        }

        return result;
    }
}