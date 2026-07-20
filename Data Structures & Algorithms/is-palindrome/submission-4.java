class Solution {
    public boolean isPalindrome(String s) {
        int i=0;
        int j=s.length()-1;
        while(i<j){
            while(i<j && !alphanumeric(s.charAt(i))) i++;
            while(i<j && !alphanumeric(s.charAt(j))) j--;

            if((Character.toLowerCase(s.charAt(i)))!=(Character.toLowerCase(s.charAt(j)))){
                return false;
            }
            i++;
            j--;
        } 
        return true;
    }
    public boolean alphanumeric(char c){
        return((c>='a' && c<='z') ||
               (c>='A' && c<='Z') ||
               (c>='0' && c<='9'));
    }
}
