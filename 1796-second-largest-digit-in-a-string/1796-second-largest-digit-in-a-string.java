class Solution {
    public int secondHighest(String s) {
       String nums = s.replaceAll("[^0-9]","");

       int max = -1;
       int secMax = -1;

       for(int i=0;i<nums.length();i++){
            int digit = nums.charAt(i) - '0';

            if(digit > max){
                secMax = max;
                max = digit;
            }else if(secMax < digit && digit != max){
                secMax = digit;
            }
       }
       return secMax;
    }
}