// sum of any 2 side must greater than 3rd 
// loop lagao aur 4 condition saisfy to sum return 
// sum banao ,aur sum1 ,2 ,3 >3rd side  

// sort.nums;  why woring

// array sort krna pade ga 

// ArrayIndexOutOfBoundsException
class Solution {
    public int largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        int sum ,sum1 ,sum2, sum3=0;
        int a , b , c ,perimeter;
        for(int i=nums.length-1;i>=2 ;i--){
        a=nums[i-2];
        b=nums[i-1];
        c=nums[i];
        if(a+b>c) {perimeter=a+b+c; return perimeter;}
        // else return 0;
        }
        // else
         return 0;
        

        
    }
}