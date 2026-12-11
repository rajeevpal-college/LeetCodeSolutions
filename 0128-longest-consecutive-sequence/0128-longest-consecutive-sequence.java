// Hashing se krna h na ki sorting se 

// // array ko sort kro , if condition se consecutiveness check kro

// // errors
// // 1off by one count
// // 2if sare sequence hue to else chale ga nhi to count2 no update 
// // 3duplicate honge to ?
// // 4empty array ?


// class Solution {
//     public int longestConsecutive(int[] nums) {
//         if(nums.length==0){return 0;}
//         // nums.sortArray();
//         // nums.sort();
//         Arrays.sort(nums);
//         int curr=nums[0];
//         int count1=1;
//         int count2=1;

//         //edge case:empty array 
//         // if(Array.length(nums)==0){return 0;}
        

//         for(int i=1;i<nums.length;i++){
//             // if ((curr+1)==nums[i]||curr==nums[i]){ curr=nums[i]; count1++; }
//             if(curr==nums[i]){continue;}

//             else if ((curr+1)==nums[i]){ curr=nums[i]; count1++; }

//             else {
//                 curr=nums[i]; 
//                   if(count1>count2){count2=count1; count1=1;}
//                   else count1=1;}
        
//         }
//         // return count2;
//         return Math.max(count1,count2);

        
//     }
// }
// // off by one count , akela number bhi 1 hoga to count 1 se start hoga na ki count=0 se
// // 2Math.max(count1,count2);
// // hudden edge case to if conditions  start m laga do 

// // wrong
// // Array.length(NammeOfArray) 
// // nameofArray.length()


// // learning 
// // nameofArray.length();
// //  vs Arrays.sort(nameOfArray)
// // Math.max(one,2nd) not s: Maths.max 


class Solution {
    public int longestConsecutive(int[] nums) {
        //edge case :empty array
        if(nums.length==0){
            return 0;
        }
        //HashSet 
        HashSet<Integer> set =new HashSet<>();
        for(int num:nums){
            set.add(num);
        }

        int longest=0;
        //hasSet loop

        for(int num:set){
            if(!set.contains(num-1)){
                int currNum=num;
                int currStreak=1;

        while(set.contains(currNum+1)){
            currNum++;
            currStreak++;

        }

        //max length update
        longest =Math.max(currStreak,longest);
    } 
    }
    return longest;
}
}