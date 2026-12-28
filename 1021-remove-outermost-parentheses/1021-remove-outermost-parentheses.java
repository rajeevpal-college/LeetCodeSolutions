// class Solution {
//     public String removeOuterParentheses(String s) {
//         int count1=0,count2=0;
//         // int n=String.size(s);
//         int  n=s.length();
//         String sRet;


//         for(int i=0;i<n;i++){
//         // if(s[i]=='('){count1++;}

//         // else if(s[i]==')'){count2--;}
//         if(s.charAt(i)=='('){if(count1>0){}count1++;}
        
//         else if(s.charAt(i)==')'){count1--=;}

//         }
//         int min =Math.min(count1,count2);
        

//         for(int i=0;i<min;i++){

//             // sret[i]="()";
//             sRet.charAt(i)="()";
//             // sret[i+]

//         }

//         return sRet;

        
//     }
// }


class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        int count =0;

        for(char c:s.toCharArray()){
            if(c=='('){
                if(count >0) ans.append(c);
                count++;
            }else{
                count--;
                if(count>0)ans.append(c);
            }
        }
        return ans.toString();
        
    }
}