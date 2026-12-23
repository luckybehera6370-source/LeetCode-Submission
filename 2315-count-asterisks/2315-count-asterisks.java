class Solution {
    public int countAsterisks(String s) {
        boolean inside = false;
        int count = 0;

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch == '|'){
                inside = !inside;
            }else if(ch =='*' && !inside){
                count++;
            }
        }
        return count;
    }
}